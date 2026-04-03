package org.example.inventoryservicelogistics.model;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "comment")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    private String id;
    private String warehouseId;
    private String orderId;
    private String clientId;
    private String message;
}
