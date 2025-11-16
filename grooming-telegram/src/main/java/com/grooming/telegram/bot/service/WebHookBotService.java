package com.grooming.telegram.bot.service;

import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Service
public class WebHookBotService
{
    public BotApiMethod<?> onWebhookUpdateReceived(Update update)
    {
        String chatId = String.valueOf(update.getMessage().getChatId());
        String text = "Кот мой кот, любимый кот, самый лучший, самый классный, как бурак пиздец он красный";
        return new SendMessage(chatId, text);
    }
}
