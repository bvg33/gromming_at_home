package com.grooming.telegram.bot;

import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.config.BotConfig;
import com.grooming.telegram.bot.service.UserService;
import com.grooming.telegram.bot.service.WebHookBotService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramWebhookBot;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.bots.AbsSender;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Slf4j
@Component
public class WebhookBot extends TelegramWebhookBot
{
    @Autowired
    private BotConfig botConfig;

    @Autowired
    private WebHookBotService botService;

    @Autowired
    private UserService userService;

    @Override
    public BotApiMethod<?> onWebhookUpdateReceived(Update update)
    {
        if (!botService.isValidUpdate(update))
        {
            return null;
        }

        Long userId = botService.getUserId(update);

        Long chatIdFromMessage = botService.getChatId(update);
       // Long chatIdFromDb = userService.getChatIdByUserId(userId);
//        if (!chatIdFromMessage.equals(chatIdFromDb))
//        {
//            userService.saveOrUpdateUserInfo(userId, chatIdFromMessage);
//        }

        String commandTypeString = botService.getCommandTypeString(update);
        CommandTypes commandType = CommandTypes.fromString(commandTypeString);
        String updateData = botService.getUpdateData(update);
        try
        {
            execute(botService.doCommand(userId, chatIdFromMessage, commandType, updateData));
        }
        catch (TelegramApiException e)
        {
            throw new RuntimeException(e);
        }

        return null;
    }

    public BotApiMethod<?> onResponseError(Update update)
    {
        Long chatId = botService.getChatId(update);
        Long userId = botService.getUserId(update);
        try
        {
            execute( botService.doCommand(userId, chatId, CommandTypes.ERROR, null));
        }
        catch (TelegramApiException e)
        {
            throw new RuntimeException(e);
        }

        return null;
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
