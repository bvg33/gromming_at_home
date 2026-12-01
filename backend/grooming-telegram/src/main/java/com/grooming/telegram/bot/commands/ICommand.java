package com.grooming.telegram.bot.commands;

import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

public interface ICommand extends IKeyBoardEntity
{
    CommandTypes getCommandType();

    BotApiMethod<?> doCommand(Long userId, Long chatId, String updateData);

    default void fillButtonContent(InlineKeyboardButton button)
    {
        String typeString = getCommandType().getTypeString();

        button.setText(typeString);
        button.setCallbackData(typeString);
    }
}
