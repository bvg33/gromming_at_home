package com.grooming.telegram.bot.commands.calendar;

import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.commands.ICommand;
import com.grooming.telegram.bot.commands.IKeyBoardEntity;
import com.grooming.telegram.bot.commands.utils.KeyboardUtils;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.time.temporal.TemporalField;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
public class CalendarCommand implements ICommand
{
    @Override
    public CommandTypes getCommandType()
    {
        return CommandTypes.CALENDAR;
    }

    @Override
    public BotApiMethod<?> doCommand(Long userId, Long chatId, String updateData)
    {
        String[] splitCommandData = updateData.split("_");
        int year = splitCommandData.length == 1 ? LocalDate.now().getYear() : Integer.parseInt(splitCommandData[1]);
        int month = splitCommandData.length == 1 ? LocalDate.now().getMonthValue() : Integer.parseInt(splitCommandData[2]);

        List<List<InlineKeyboardButton>> keyboard = new ArrayList<>();

        YearMonth currentYearMonth = YearMonth.of(year, month);
        keyboard.add(createCalendarHeader(currentYearMonth));
        keyboard.add(createWeekdaysButtons());
        keyboard.addAll(createDaysButtons(currentYearMonth));

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.setKeyboard(keyboard);

        SendMessage msg = new SendMessage();
        msg.setChatId(chatId);
        msg.setText("📅 Выберите дату");
        msg.setReplyMarkup(markup);

        return msg;
    }

    private List<InlineKeyboardButton> createCalendarHeader(YearMonth currentYearMonth)
    {
        List<IKeyBoardEntity> keyBoardEntities = new ArrayList<>();
        YearMonth prevYearMonth = currentYearMonth.minusMonths(1);
        CalendarButton prevMonthButton = new CalendarButton("<<", createMonthButtonData(prevYearMonth));
        keyBoardEntities.add(prevMonthButton);

        String displayMonthName = currentYearMonth.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
        CalendarButton currentMonthButton = new CalendarButton(displayMonthName + " " + currentYearMonth.getYear(), "ignore");
        keyBoardEntities.add(currentMonthButton);

        YearMonth nextYearMonth = currentYearMonth.plusMonths(1);
        CalendarButton nextMonthButton = new CalendarButton(">>", createMonthButtonData(nextYearMonth));
        keyBoardEntities.add(nextMonthButton);
        return KeyboardUtils.createKeyBoardRows(keyBoardEntities, 3).get(0);
    }

    private String createMonthButtonData(YearMonth yearMonth)
    {
        return String.format("%s_%d_%d", CommandTypes.CALENDAR.getTypeString(), yearMonth.getYear(), yearMonth.getMonthValue());
    }

    private List<InlineKeyboardButton> createWeekdaysButtons()
    {
        List<IKeyBoardEntity> keyBoardEntities = new ArrayList<>();
        for (DayOfWeek day : DayOfWeek.values())
        {
            String shortName = day.getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
            keyBoardEntities.add(new CalendarButton(shortName, "ignore"));
        }

        return KeyboardUtils.createKeyBoardRows(keyBoardEntities, 7).get(0);
    }

    private List<List<InlineKeyboardButton>> createDaysButtons(YearMonth yearMonth)
    {
        TemporalField temporalField = WeekFields.of(Locale.getDefault()).weekOfMonth();

        int monthLength = yearMonth.lengthOfMonth();
        int weeksInMonth = yearMonth.atEndOfMonth().get(temporalField) - yearMonth.atDay(1).get(temporalField) + 1 ;
        int startDay = yearMonth.atDay(1).getDayOfWeek().getValue();
        int lastDay = yearMonth.atDay(monthLength).getDayOfWeek().getValue();
        int dayOfMonth = 0;
        List<IKeyBoardEntity> keyBoardEntities = new ArrayList<>();
        for (int i = 0; i < weeksInMonth ; i++)
        {
            for (int j = 1; j <= 7; j++)
            {
                if ((i == 0 && j < startDay) || (i == weeksInMonth - 1 && j > lastDay))
                {
                    keyBoardEntities.add(new CalendarButton(" ", "ignore"));
                }
                else
                {
                    dayOfMonth++;
                    CalendarButton button = new CalendarButton(String.valueOf(dayOfMonth), createDayButtonData(yearMonth, dayOfMonth));
                    keyBoardEntities.add(button);
                }
            }
        }

        return KeyboardUtils.createKeyBoardRows(keyBoardEntities, 7);
    }

    private String createDayButtonData(YearMonth yearMonth, int dayOfMonth)
    {
        long millis = yearMonth.atDay(dayOfMonth)
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli();
        return String.format("%s_%d", CommandTypes.GET_DAY_SLOTS.getTypeString(), millis);
    }
}
