package com.grooming.telegram.bot.commands.animal;

import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.commands.ICommand;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class GetAnimalCommand implements ICommand
{
    @Value("${telegram.bot.animals.service.url}")
    private String animalsUrl;

    @Override
    public CommandTypes getCommandType()
    {
        return CommandTypes.GET_ANIMAL;
    }

    @Override
    public BotApiMethod<?> doCommand(Long userId, Long chatId, String updateData)
    {
        String slotTime = updateData.split("_")[1];
        String url = animalsUrl + "/" + slotTime;
        Animal animal = new RestTemplate().getForObject(url, Animal.class);

        SendMessage sendMessage = new SendMessage(chatId.toString(), animal.toTelegramString());
        return sendMessage;
    }
}
