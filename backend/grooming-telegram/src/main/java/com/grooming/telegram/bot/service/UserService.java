package com.grooming.telegram.bot.service;

import com.grooming.telegram.bot.repository.TelegramUserRepository;
import com.grooming.telegram.bot.user.TelegramUser;
import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@AllArgsConstructor
public class UserService
{
    private static final String USER_PREFIX = "tg:user:";

    private static final String BOOKING_PREFIX = "booking:";


    private final TelegramUserRepository repository;

    private RedisTemplate<String, Long> redisTemplate;

    public void saveOrUpdateUserInfo(Long userId, Long chatId)
    {
        TelegramUser user = repository.findById(userId).orElse(new TelegramUser());

        user.setTelegramUserId(userId);
        user.setChatId(chatId);
        repository.save(user);

        redisTemplate.opsForValue().set(USER_PREFIX + userId, chatId);
    }

    public Long getChatIdByUserId(Long userId)
    {
        Long chatId = redisTemplate.opsForValue().get(USER_PREFIX + userId);
        if (chatId != null)
        {
            return chatId;
        }

        TelegramUser user = repository.findById(userId).orElse(null);
        if (user != null)
        {
            chatId = user.getChatId();
        }

        return chatId;
    }

    public void saveSlotForUser(Long userId, Long slotTime)
    {
//        String key = BOOKING_PREFIX + userId;
//        redisTemplate.opsForValue().set(key, slotTime, Duration.ofMinutes(15));
    }

    public Long getSlotTime(Long userId)
    {
        Long value = redisTemplate.opsForValue().get(BOOKING_PREFIX + userId);
        if (value == null)
        {
            return null;
        }

        return value;
    }

    public void clearSlotForUser(Long userId)
    {
        redisTemplate.delete(BOOKING_PREFIX + userId);
    }
}
