package com.internship.grid07assigm.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class NotificationScheduler
{

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Scheduled(fixedRate = 300000)
    public void processNotifications()
    {

        Set<String> keys = redisTemplate.keys("user:*:pending_notifs");

        if (keys == null) return;

        for (String key : keys) {

            List<Object> messages = redisTemplate.opsForList().range(key, 0, -1);

            if (messages != null && !messages.isEmpty()) {

                int count = messages.size();

                System.out.println
                        ("Summarized Notification: " + count + " new interactions on your posts");

                redisTemplate.delete(key);
            }
        }
    }
}