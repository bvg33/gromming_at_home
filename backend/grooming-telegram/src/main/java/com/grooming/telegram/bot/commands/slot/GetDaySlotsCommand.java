package com.grooming.telegram.bot.commands.slot;

import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.commands.ICommand;
import com.grooming.telegram.bot.commands.utils.KeyboardUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.Arrays;
import java.util.List;

@Component
public class GetDaySlotsCommand implements ICommand
{
    private static final int BUTTONS_IN_RAW = 2;

    @Value("${telegram.bot.slots.service.url}")
    private String slotsUrl;

    @Override
    public CommandTypes getCommandType()
    {
        return CommandTypes.GET_DAY_SLOTS;
    }

    @Override
    public BotApiMethod<?> doCommand(Long userId, Long chatId, String updateData)
    {
        String day = updateData.split("_")[1];
        String url = slotsUrl + "/" + day;
        Slot[] slotsArray = new RestTemplate().getForObject(url, Slot[].class);

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rows = KeyboardUtils.createKeyBoardRows(Arrays.asList(slotsArray), BUTTONS_IN_RAW);
        markup.setKeyboard(rows);

        SendMessage sendMessage = new SendMessage(chatId.toString(), "Выберите любое удобное для вас свободное время");
        sendMessage.setReplyMarkup(markup);
        return sendMessage;
    }
}
