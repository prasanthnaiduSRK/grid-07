package com.internship.grid07assigm.Service;


import com.internship.grid07assigm.Model.Post;
import com.internship.grid07assigm.Repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PostService
{
    @Autowired
    private PostRepository postrepository;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public Post createpost(Post post)
    {
        post.setCreatedAt(LocalDateTime.now());
        return postrepository.save(post);
    }
    public String likePost(Long postId)
    {
        Post post = postrepository.findById(postId).orElseThrow();
        String key = "post:" + postId + ":virality_score";
        redisTemplate.opsForValue().increment(key, 20);
        System.out.print("Like hit kotadra ungamma");
        return "Post liked";
    }
}
