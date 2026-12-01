package com.grooming.telegram.bot.commands.animal;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.grooming.telegram.bot.commands.CommandTypes;
import com.grooming.telegram.bot.commands.ICommand;
import com.grooming.telegram.bot.service.UserService;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class PutAnimalCommand implements ICommand
{
    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private UserService userService;

    @Value("${telegram.bot.animals.service.url}")
    private String animalsUrl;

    @Override
    public CommandTypes getCommandType()
    {
        return CommandTypes.PUT_ANIMAL;
    }

    @SneakyThrows
    @Override
    public BotApiMethod<?> doCommand(Long userId, Long chatId, String updateData)
    {
        Animal animal = mapper.readValue(updateData, Animal.class);
        Long slotTime = userService.getSlotTime(userId);
        PostRequestBody postRequestBody = new PostRequestBody(animal, slotTime);
        ResponseEntity<Void> response = new RestTemplate().postForEntity(animalsUrl + "/create", postRequestBody, Void.class);

        if (response.getStatusCode() == HttpStatus.CREATED)
        {
            SendMessage sendMessage = new SendMessage(chatId.toString(), "Запись успешно добавлена, вам позвонят для подтвержения бронирования");
            return sendMessage;
        }

        throw new RuntimeException("ВОт говно");
    }

    @AllArgsConstructor
    private static class PostRequestBody
    {
        private final Animal animal;

        private final Long slotTime;
    }
}
