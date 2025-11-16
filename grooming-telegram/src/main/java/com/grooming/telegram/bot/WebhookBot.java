package com.grooming.telegram.bot;

import com.grooming.telegram.bot.config.BotConfig;
import com.grooming.telegram.bot.service.WebHookBotService;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramWebhookBot;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updates.SetWebhook;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class WebhookBot extends TelegramWebhookBot
{
    @Autowired
    private BotConfig botConfig;

    @Autowired
    private WebHookBotService botService;

    @Override
    public BotApiMethod<?> onWebhookUpdateReceived(Update update)
    {
        return botService.onWebhookUpdateReceived(update);
    }

    @Override
    public String getBotToken()
    {
        return botConfig.getToken();
    }

    @Override
    public String getBotPath()
    {
        return botConfig.getBotPath();
    }

    @Override
    public String getBotUsername()
    {
        return botConfig.getUsername();
    }
}
