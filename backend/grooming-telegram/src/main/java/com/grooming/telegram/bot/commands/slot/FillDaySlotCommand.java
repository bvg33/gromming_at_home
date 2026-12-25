package com.grooming.telegram.bot.commands.slot;

import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.commands.ICommand;
import com.grooming.telegram.bot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.api.objects.webapp.WebAppInfo;

import java.util.List;

@Component
public class FillDaySlotCommand implements ICommand
{
    @Autowired
    private UserService userService;

    @Override
    public CommandTypes getCommandType()
    {
        return CommandTypes.FILL_DAY_SLOT;
    }

    @Override
    public BotApiMethod<?> doCommand(Long userId, Long chatId, String updateData)
    {
        long slotTime = Long.parseLong(updateData.split("_")[1]);
        userService.saveSlotForUser(userId, slotTime);

        WebAppInfo webApp = new WebAppInfo();
        webApp.setUrl("https://groomingathome.loan/app");

        KeyboardButton button = new KeyboardButton();
        button.setText("🐾 Записаться на груминг");
        button.setWebApp(webApp);

        KeyboardRow row = new KeyboardRow();
        row.add(button);

        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup();
        markup.setKeyboard(List.of(row));

        SendMessage sendMessage = new SendMessage(chatId.toString(), "Нажмите кнопку ниже и заполните информацию о собаке");
        sendMessage.setReplyMarkup(markup);
        return sendMessage;
    }
}
