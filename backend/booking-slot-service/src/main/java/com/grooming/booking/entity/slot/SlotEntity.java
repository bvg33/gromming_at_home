package com.grooming.booking.entity.slot;

import com.grooming.booking.entity.animal.AnimalEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "slots")
@NoArgsConstructor
public class SlotEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    private long time;

    @OneToOne(mappedBy = "slot", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Setter
    @Getter
    private AnimalEntity animal;

    public SlotEntity(long time)
    {
        this.time = time;
    }
}
