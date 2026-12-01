package com.grooming.telegram.bot.commands.error;

import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.commands.ICommand;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class ErrorCommand implements ICommand
{
    @Override
    public CommandTypes getCommandType()
    {
        return CommandTypes.ERROR;
    }

    @Override
    public BotApiMethod<?> doCommand(Long userId, Long chatId, String updateData)
    {
        String text = "Что-то пошло не так, проверьте отправленную комманду или повторите попытку позже";
        return new SendMessage(chatId.toString(), text);
    }
}
