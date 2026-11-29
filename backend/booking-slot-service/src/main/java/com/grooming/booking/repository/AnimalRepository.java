package com.grooming.booking.repository;

import com.grooming.booking.entity.animal.AnimalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnimalRepository extends JpaRepository<AnimalEntity, Long>
{
    AnimalEntity findBySlotTime(long time);
}
