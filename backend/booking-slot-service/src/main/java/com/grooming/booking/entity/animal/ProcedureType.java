package com.grooming.booking.entity.animal;

import lombok.Getter;

public enum ProcedureType
{
    GROOMING("Грумминг"),
    TRIMMING("Тримминг"),
    WASHING("Мойка");

    @Getter
    private String ruName;

    ProcedureType(String ruName)
    {
        this.ruName = ruName;
    }
}
