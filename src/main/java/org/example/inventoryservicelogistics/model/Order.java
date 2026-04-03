package org.example.inventoryservicelogistics.model;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    private String orderId;

    private double height;
    private double length;
    private double width;
}
