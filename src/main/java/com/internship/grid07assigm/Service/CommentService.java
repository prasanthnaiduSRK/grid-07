package com.internship.grid07assigm.Service;

import com.internship.grid07assigm.Model.Comment;
import com.internship.grid07assigm.Model.Post;
import com.internship.grid07assigm.Repository.CommentRepository;
import com.internship.grid07assigm.Repository.PostRepository;
import com.internship.grid07assigm.Repository.botRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private botRepository botRepository;

    @Autowired
    private PostRepository postRepository;

    public Comment addcomment(Long postId, Comment comment)
    {
        comment.setPostId(postId);
        comment.setCreatedAt(LocalDateTime.now());

        boolean isBot = botRepository.existsById(comment.getAuthorId());

        if (isBot)
        {
            String botKey = "post:" + postId + ":bot_count";
            Long count = redisTemplate.opsForValue().increment(botKey);
            if (count > 100)
            {
                throw new RuntimeException("Bot limit exceeded");
            }

            Post post = postRepository.findById(postId).orElseThrow();
            Long humanId = post.getAuthorId();

            String cooldownKey = "cooldown:bot_" + comment.getAuthorId() + ":human_" + humanId;
            Boolean exists = redisTemplate.hasKey(cooldownKey);

            if (Boolean.TRUE.equals(exists))
            {
                throw new RuntimeException("Cooldown active - try later");
            }
            redisTemplate.opsForValue().set(cooldownKey, "1", 10, TimeUnit.MINUTES);

            String notifCooldownKey = "user:" + humanId + ":notif_cooldown";
            String notifListKey = "user:" + humanId + ":pending_notifs";
            String message = "Bot " + comment.getAuthorId() + " commented on your post";

            Boolean notifExists = redisTemplate.hasKey(notifCooldownKey);

            if (Boolean.TRUE.equals(notifExists))
            {
                redisTemplate.opsForList().rightPush(notifListKey, message);
            }
            else
            {
                System.out.println("Push Notification Sent to User: " + humanId);
                redisTemplate.opsForValue().set(notifCooldownKey, "1", 15, TimeUnit.MINUTES);
            }
        }

        return commentRepository.save(comment);
    }
}