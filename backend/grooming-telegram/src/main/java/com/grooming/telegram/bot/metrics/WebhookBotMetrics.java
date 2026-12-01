package com.grooming.telegram.bot.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class WebhookBotMetrics
{
    private final Counter updatesReceived;
    private final Counter updatesFailed;

    @Autowired
    public WebhookBotMetrics(MeterRegistry registry)
    {
        updatesReceived = Counter.builder("telegram_bot_updates_received")
                .description("Number of Telegram updates received")
                .register(registry);

        updatesFailed = Counter.builder("telegram_bot_updates_failed")
                .description("Number of failed Telegram updates")
                .register(registry);
    }

    public void incrementReceived()
    {
        updatesReceived.increment();
    }

    public void incrementFailed()
    {
        updatesFailed.increment();
    }
}
