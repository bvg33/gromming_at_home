package com.grooming.booking.repository;

import com.grooming.booking.entity.slot.SlotEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SlotBookingRepository extends JpaRepository<SlotEntity, Long>
{
    @EntityGraph(attributePaths = "animal")
    List<SlotEntity> findByTimeBetween(long start, long end);

    @EntityGraph(attributePaths = "animal")
    SlotEntity findByTime(long time);
}
