package org.example.inventoryservicelogistics.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.inventoryservicelogistics.event.OrderCancelledEvent;
import org.example.inventoryservicelogistics.model.Comment;
import org.example.inventoryservicelogistics.service.CommentService;
import org.example.inventoryservicelogistics.service.InventoryService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaConsumer {
    private final CommentService commentService;
    private final InventoryService inventoryService;

    @KafkaListener(topics = "cancel-order", groupId = "inventory-service")
    public void cancelOrder(OrderCancelledEvent orderCancelledEvent){

        var comment = Comment.builder()
                .orderId(orderCancelledEvent.getOrderId())
                .message(orderCancelledEvent.getReason())
                .clientId(orderCancelledEvent.getClientId())
                .warehouseId(orderCancelledEvent.getWarehouseId())
                .build();
        inventoryService.releaseOrder(orderCancelledEvent.getOrderId());
        commentService.addComment(comment);

        log.info(" {} order is canceled", orderCancelledEvent.getOrderId());
    }
}
