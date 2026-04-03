package org.example.inventoryservicelogistics.dto.response;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderInWareHouseResponse {

    private String orderId;
    private double height;
    private double length;
    private double width;
    private double weight;

    private String wareHouseId;
}
