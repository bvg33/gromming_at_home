package com.grooming.telegram.bot.commands.start;

import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.commands.CommandsProvider;
import com.grooming.telegram.bot.commands.ICommand;
import com.grooming.telegram.bot.commands.IKeyBoardEntity;
import com.grooming.telegram.bot.commands.utils.KeyboardUtils;
import com.grooming.telegram.bot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.List;

@Component
public class StartCommand implements ICommand
{
    @Autowired
    private CommandsProvider commandsProvider;

    @Autowired
    private UserService userService;

    @Override
    public CommandTypes getCommandType()
    {
        return CommandTypes.START;
    }

    @Override
    public BotApiMethod<?> doCommand(Long userId, Long chatId, String updateData)
    {
        //userService.saveOrUpdateUserInfo(userId, chatId);

        String text = "Для начала работы необходимо открыть календарь и выбрать удобную дату грумминга:";

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        IKeyBoardEntity keyBoardEntity  = commandsProvider.getSuitableCommand(CommandTypes.CALENDAR);
        List<List<InlineKeyboardButton>> rows = KeyboardUtils.createKeyBoardRows(List.of(keyBoardEntity), 1);
        markup.setKeyboard(rows);

        SendMessage sendMessage = new SendMessage(chatId.toString(), text);
        sendMessage.setReplyMarkup(markup);
        return sendMessage;
    }
}
