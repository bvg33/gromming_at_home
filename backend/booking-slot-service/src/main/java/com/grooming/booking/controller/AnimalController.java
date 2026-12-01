package com.grooming.booking.controller;

import com.grooming.booking.dto.AnimalDto;
import com.grooming.booking.entity.animal.AnimalEntity;
import com.grooming.booking.service.AnimalService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/animals")
public class AnimalController
{
    @Autowired
    private AnimalService animalService;

    @GetMapping("/{slotTime}")
    public AnimalDto getAnimalBySlotTime(@PathVariable long slotTime)
    {
        AnimalEntity animal = animalService.findAnimalBySlotTime(slotTime);
        return new AnimalDto(animal.getType().getRuName(), animal.getBreed(), animal.getProcedureType().getRuName());
    }

    @PostMapping("/{create}")
    public ResponseEntity<Void> createAnimal(@RequestBody AnimalCreateRequestBody animalCreateRequestBody)
    {
        animalService.bookAnimalForSlot(animalCreateRequestBody.slotTime, animalCreateRequestBody.animal);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @AllArgsConstructor
    @Getter
    private static class AnimalCreateRequestBody
    {
        private final AnimalDto animal;

        private final Long slotTime;
    }
}
