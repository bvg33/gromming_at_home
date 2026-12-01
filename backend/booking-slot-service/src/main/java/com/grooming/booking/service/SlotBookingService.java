package com.grooming.booking.service;

import com.grooming.booking.entity.slot.SlotEntity;
import com.grooming.booking.repository.SlotBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
public class SlotBookingService
{
    @Autowired
    private SlotBookingRepository slotBookingRepository;

    @Value("${slots.per.day}")
    private int slotsPerDay;

    @Value("${time.per.slot}")
    private int timePerSlot;

    @Value("${start.grooming.time}")
    private int startGroomingTime;

    public List<SlotEntity> getAllSlots()
    {
        return slotBookingRepository.findAll();
    }

    public List<SlotEntity> getSlotsByDay(long dateTime)
    {
        return slotBookingRepository.findByTimeBetween(dateTime, dateTime + TimeUnit.DAYS.toMillis(1) - 1);
    }

    public List<SlotEntity> createEntitiesForDayFromStartDate(long dateTime)
    {
        dateTime += TimeUnit.HOURS.toMillis(this.startGroomingTime);
        List<SlotEntity> entities = new ArrayList<>();
        for (int i = 0; i < slotsPerDay; i++)
        {
            entities.add(new SlotEntity(dateTime));
            dateTime = dateTime + TimeUnit.HOURS.toMillis(timePerSlot);
        }

        slotBookingRepository.saveAll(entities);
        return entities;
    }

    public SlotEntity getSlotByTime(long time)
    {
        return slotBookingRepository.findByTime(time);
    }

    public void save(SlotEntity slotEntity)
    {
        slotBookingRepository.save(slotEntity);
    }
}
