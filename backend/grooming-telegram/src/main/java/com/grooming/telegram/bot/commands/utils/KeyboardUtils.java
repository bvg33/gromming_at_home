package com.grooming.telegram.bot.commands.utils;

import com.grooming.telegram.bot.commands.IKeyBoardEntity;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.List;

public class KeyboardUtils
{
    public static List<List<InlineKeyboardButton>> createKeyBoardRows(List<? extends IKeyBoardEntity> keyBoardEntities, int buttonsInRaw)
    {
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        List<InlineKeyboardButton> buttonsInRow = new ArrayList<>();
        for (int i = 0; i < keyBoardEntities.size(); i++)
        {
            InlineKeyboardButton button = new InlineKeyboardButton();
            keyBoardEntities.get(i).fillButtonContent(button);
            buttonsInRow.add(button);
            if ((i + 1) % buttonsInRaw == 0 || i + 1 >= keyBoardEntities.size())
            {
                rows.add(buttonsInRow);
                buttonsInRow = new ArrayList<>();
            }
        }

        return rows;
    }
}
