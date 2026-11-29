package com.grooming.telegram.bot.commands;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

public interface  IKeyBoardEntity
{
    void fillButtonContent(InlineKeyboardButton button);
}
