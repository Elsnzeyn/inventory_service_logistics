package org.example.inventoryservicelogistics.service;

import org.example.inventoryservicelogistics.dto.request.OrderRequest;
import org.example.inventoryservicelogistics.dto.request.RegisterWareHouseRequest;
import org.example.inventoryservicelogistics.dto.response.OrderInWareHouseResponse;

import java.util.List;

public interface InventoryService {

    String registerWareHouse(RegisterWareHouseRequest body, String role);

    List<OrderInWareHouseResponse> assignBulkOrders(List<OrderRequest> body);

    String releaseBulkOrders(List<String> releasedOrders);

    String releaseOrder(String orderId);

}
