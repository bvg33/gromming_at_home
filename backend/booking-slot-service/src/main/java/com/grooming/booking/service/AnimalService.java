package com.grooming.booking.service;

import com.grooming.booking.dto.AnimalDto;
import com.grooming.booking.entity.animal.AnimalEntity;
import com.grooming.booking.entity.animal.AnimalType;
import com.grooming.booking.entity.animal.ProcedureType;
import com.grooming.booking.entity.slot.SlotEntity;
import com.grooming.booking.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class AnimalService
{
    @Autowired
    private AnimalRepository animalRepository;

    @Autowired
    private SlotBookingService slotBookingService;

    public AnimalEntity findAnimalBySlotTime(long time)
    {
        return animalRepository.findBySlotTime(time);
    }

    @Transactional
    public void bookAnimalForSlot(long slotTime, AnimalDto animalDto)
    {
        AnimalEntity animal = new AnimalEntity();
        animal.setBreed(animalDto.getBreed());

        animal.setType(AnimalType.CAT);
        animal.setProcedureType(ProcedureType.GROOMING);

        SlotEntity slotEntity = slotBookingService.getSlotByTime(slotTime);
        slotEntity.setAnimal(animal);

        animalRepository.save(animal);
        slotBookingService.save(slotEntity);
    }
}
