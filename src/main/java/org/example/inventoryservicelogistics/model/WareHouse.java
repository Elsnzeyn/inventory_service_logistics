package org.example.inventoryservicelogistics.model;


import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "ware_house")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class WareHouse {

    private String id;

    private String name;

    private String location;

    @Builder.Default
    private List<Order> orders = new ArrayList<>();

    private Volume volume;

    private double capacityInM3;

    private double maxWeight;

    public void setVolume(Volume volume) {
        this.volume = volume;
        if (volume != null) {
            this.capacityInM3 = volume.getHeight() * volume.getLength() * volume.getWidth();
        }
    }
}
