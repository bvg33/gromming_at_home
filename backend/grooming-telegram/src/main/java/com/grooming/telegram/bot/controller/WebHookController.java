package com.grooming.telegram.bot.controller;

import com.grooming.telegram.bot.WebhookBot;
import com.grooming.telegram.bot.exception.UnknownTelegramCommandException;
import com.grooming.telegram.bot.metrics.WebhookBotMetrics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

@RestController
public class WebHookController
{
    @Autowired
    private WebhookBot webhookBot;

    @Autowired
    private WebhookBotMetrics metrics;

    @PostMapping("${telegram.bot.webhook-path}")
    public void onUpdate(@RequestBody Update update)
    {
        try
        {
            metrics.incrementReceived();
            webhookBot.onWebhookUpdateReceived(update);
        }
        catch (UnknownTelegramCommandException e)
        {
            webhookBot.onResponseError(update);
        }
        catch (Exception e)
        {
            metrics.incrementFailed();
            webhookBot.onResponseError(update);
        }
    }
}
