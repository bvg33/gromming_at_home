package com.grooming.booking.controller;

import com.grooming.booking.dto.SlotDto;
import com.grooming.booking.entity.slot.SlotEntity;
import com.grooming.booking.service.SlotBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/slots")
public class SlotBookingController
{
    @Autowired
    private SlotBookingService slotBookingService;

    @GetMapping("/{dayTime}")
    public List<SlotDto> getAllSlotsForDay(@PathVariable long dayTime)
    {
        List<SlotEntity> slotEntities = slotBookingService.getSlotsByDay(dayTime);
        if (slotEntities == null || slotEntities.isEmpty())
        {
            slotEntities = slotBookingService.createEntitiesForDayFromStartDate(dayTime);
        }

        return slotEntities.stream()
                .map(slotEntity -> new SlotDto(slotEntity.getTime(), slotEntity.getAnimal() != null))
                .collect(Collectors.toList());
    }
}
