package com.grooming.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SlotDto
{
    private long time;

    private boolean isBooked;
}
