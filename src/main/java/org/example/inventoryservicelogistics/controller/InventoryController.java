package org.example.inventoryservicelogistics.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.inventoryservicelogistics.dto.request.OrderRequest;
import org.example.inventoryservicelogistics.dto.request.RegisterWareHouseRequest;
import org.example.inventoryservicelogistics.dto.response.GeneralResponseDto;
import org.example.inventoryservicelogistics.dto.response.OrderInWareHouseResponse;
import org.example.inventoryservicelogistics.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/create")
    public ResponseEntity<GeneralResponseDto<String>> registerWareHouse(@Valid @RequestBody RegisterWareHouseRequest body,
                                                                      @RequestHeader("X-User-Role") String role){
        var response = GeneralResponseDto.<String>builder()
                .data(inventoryService.registerWareHouse(body, role))
                .message("Successfully registered the ").build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/reservation")
    public ResponseEntity<List<OrderInWareHouseResponse>> assignBulkOrders(@RequestBody List<OrderRequest> body){
        return ResponseEntity.ok(inventoryService.assignBulkOrders(  body));
    }

    @DeleteMapping("/release-bulk-order")
    public ResponseEntity<String> releaseBulkOrders( @RequestBody List<String> orderIds){
        return ResponseEntity.status(HttpStatus.OK).body(inventoryService.releaseBulkOrders(orderIds));
    }

    @DeleteMapping("/release-order/{orderId}")
    public ResponseEntity<String> releaseOrder(@PathVariable("orderId") String orderId){
        return ResponseEntity.status(HttpStatus.OK).body(inventoryService.releaseOrder(orderId));
    }
}
