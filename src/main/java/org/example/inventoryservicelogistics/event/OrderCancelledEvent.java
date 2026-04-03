package org.example.inventoryservicelogistics.event;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderCancelledEvent {
    private String orderId;
    private String clientId;
    private String warehouseId;
    private String reason;
}
