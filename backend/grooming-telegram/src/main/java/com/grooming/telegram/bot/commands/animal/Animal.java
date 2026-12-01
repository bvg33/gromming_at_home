package com.grooming.telegram.bot.commands.animal;

import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
public class Animal
{
    @Getter
    private String type;

    @Getter
    private String breed;

    @Getter
    private String procedureType;

    public String toTelegramString()
    {
        return String.format("%s породы %s, необходима процедура %s", type, breed, procedureType);
    }
}
