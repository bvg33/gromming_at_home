package com.grooming.telegram.bot.service;

import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.commands.CommandsProvider;
import com.grooming.telegram.bot.commands.ICommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

@Service
public class WebHookBotService
{
    @Autowired
    private CommandsProvider commandsProvider;

    public BotApiMethod<?> doCommand(Long userId, Long chatId, CommandTypes type, String updateData)
    {
        ICommand command = commandsProvider.getSuitableCommand(type);
        return command.doCommand(userId, chatId, updateData);
    }

    public String getUpdateData(Update update)
    {
        if (update.hasMessage() && update.getMessage().hasText())
        {
            return update.getMessage().getText();
        }
        else if (update.hasMessage() && update.getMessage().getWebAppData() != null)
        {
            return update.getMessage().getWebAppData().getData();
        }
        else if (update.hasCallbackQuery())
        {
            return update.getCallbackQuery().getData();
        }

        return null;
    }

    public Long getChatId(Update update)
    {
        if (update.hasMessage() && update.getMessage().hasText())
        {
            return update.getMessage().getChatId();
        }
        else if (update.hasCallbackQuery())
        {
            return update.getCallbackQuery().getMessage().getChatId();
        }

        return null;
    }

    public Long getUserId(Update update)
    {
        if (update.hasMessage())
        {
            return update.getMessage().getFrom().getId();
        }
        else if (update.hasCallbackQuery())
        {
            return update.getCallbackQuery().getMessage().getFrom().getId();
        }

        return null;
    }

    public boolean isValidUpdate(Update update)
    {
        if (getUserId(update) == null)
        {
            return false;
        }

        if (getChatId(update) == null)
        {
            return false;
        }

        if (getUpdateData(update) == null)
        {
            return false;
        }

        return true;
    }

    public String getCommandTypeString(Update update)
    {
        if (update.hasMessage() && update.getMessage().getWebAppData() != null)
        {
            return CommandTypes.PUT_ANIMAL.getTypeString();
        }

        return getUpdateData(update).split("_")[0];
    }
}
