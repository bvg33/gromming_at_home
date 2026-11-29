package com.grooming.booking.entity.animal;

import lombok.Getter;

public enum AnimalType
{
    DOG("Собака"),
    CAT("Кошка");

    @Getter
    private String ruName;

    AnimalType(String ruName)
    {
        this.ruName = ruName;
    }
}
