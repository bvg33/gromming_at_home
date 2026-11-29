package com.grooming.telegram.bot.commands.calendar;

import com.grooming.telegram.bot.commands.IKeyBoardEntity;
import lombok.AllArgsConstructor;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

@AllArgsConstructor
public class CalendarButton implements IKeyBoardEntity
{
    private final String text;

    private final String data;

    @Override
    public void fillButtonContent(InlineKeyboardButton button)
    {
        button.setText(text);
        button.setCallbackData(data);
    }
}
