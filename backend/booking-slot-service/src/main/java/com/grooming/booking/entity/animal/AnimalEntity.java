package com.grooming.booking.entity.animal;

import com.grooming.booking.entity.slot.SlotEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "animals")
@NoArgsConstructor
public class AnimalEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "slot_id", unique = true)
    @Setter
    private SlotEntity slot;

    @Enumerated(EnumType.STRING)
    @Setter
    @Getter
    private AnimalType type;

    @Setter
    @Getter
    private String breed;

    @Enumerated(EnumType.STRING)
    @Setter
    @Getter
    private ProcedureType procedureType;
}
