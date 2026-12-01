package com.grooming.telegram.bot.commands;

import com.grooming.telegram.bot.exception.UnknownTelegramCommandException;
import lombok.Getter;

public enum CommandTypes
{
    START("/start"),
    ERROR("/error"),

    CALENDAR("/calendar"),
    GET_DAY_SLOTS("/getDaySlots"),

    GET_ANIMAL("/getAnimal"),

    PUT_ANIMAL("/putAnimal"),

    FILL_DAY_SLOT("/fillDaySlot");

    @Getter
    private String typeString;

    CommandTypes(String typeString)
    {
        this.typeString = typeString;
    }

    public static CommandTypes fromString(String value)
    {
        for (CommandTypes commandType : CommandTypes.values())
        {
            if (commandType.getTypeString().equals(value))
            {
                return commandType;
            }
        }

        throw new UnknownTelegramCommandException("Unknown command type: " + value);
    }
}
