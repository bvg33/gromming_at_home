package com.grooming.telegram.bot.commands.slot;

import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.commands.IKeyBoardEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@NoArgsConstructor
@Getter
public class Slot implements IKeyBoardEntity
{
    private static final String TIME_FORMAT_PATTERN = "dd.MM,HH:mm";

    private long time;

    private boolean booked;

    @Override
    public void fillButtonContent(InlineKeyboardButton button)
    {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(TIME_FORMAT_PATTERN, new Locale("ru"));
        String formattedTime = Instant.ofEpochMilli(time).atZone(ZoneId.systemDefault()).format(formatter);
        String status = booked ? "❌" : "✅";
        String text = String.format("\uD83D\uDCC5%s%s", formattedTime, status);
        button.setText(text);
        button.setCallbackData(String.format("%s_%d", CommandTypes.FILL_DAY_SLOT.getTypeString(), time));
    }
}
