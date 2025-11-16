package com.grooming.telegram.controller;

import com.grooming.telegram.bot.WebhookBot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

@RestController
@PropertySource("classpath:bot.properties")
public class WebHookController
{
    @Autowired
    private WebhookBot webhookBot;

    @PostMapping("${telegram.bot.webhook-path}")
    public BotApiMethod<?> onUpdate(@RequestBody Update update)
    {
        return webhookBot.onWebhookUpdateReceived(update);
    }
}
