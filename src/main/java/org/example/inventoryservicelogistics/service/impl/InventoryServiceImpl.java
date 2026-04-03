package org.example.inventoryservicelogistics.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.inventoryservicelogistics.dto.request.OrderRequest;
import org.example.inventoryservicelogistics.dto.request.RegisterWareHouseRequest;
import org.example.inventoryservicelogistics.dto.response.OrderInWareHouseResponse;
import org.example.inventoryservicelogistics.exception.PermissionDeniedException;
import org.example.inventoryservicelogistics.exception.NotFoundException;
import org.example.inventoryservicelogistics.model.Order;
import org.example.inventoryservicelogistics.model.Volume;
import org.example.inventoryservicelogistics.model.WareHouse;
import org.example.inventoryservicelogistics.repository.InventoryRepository;
import org.example.inventoryservicelogistics.service.InventoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    public String registerWareHouse(RegisterWareHouseRequest body, String role) {

        if (!role.equals("WAREHOUSE_MANAGER")) {
            throw new PermissionDeniedException("Only warehouse managers allows to create a warehouse model");
        }

        var volume = Volume.builder()
                .width(body.getVolume().getWidth())
                .height(body.getVolume().getHeight())
                .length(body.getVolume().getLength())
                .build();

        var wareHouse = WareHouse.builder()
                .name(body.getName())
                .location(body.getLocation())
                .maxWeight(body.getMaxWeight())
                .volume(volume)
                .build();
        inventoryRepository.save(wareHouse);

        return String.format("%s warehouse is register", wareHouse.getName());
    }

//    public boolean checkInventoryVolume(VolumeRequest body){
//       return inventoryRepository.findAvailableSpace(body.getHeight(), body.getLength(), body.getWidth()).isPresent();
//    }

    @Transactional
    public List<OrderInWareHouseResponse> assignBulkOrders(List<OrderRequest> orderRequests) {

        List<OrderInWareHouseResponse> orderInWareHouses = new ArrayList<>();

        for (OrderRequest orderRequest : orderRequests) {

            var wareHouse = findAvailableWareHouse(orderRequest);

            if (wareHouse == null) {
                continue;
            }

            var orderInWareHouse = OrderInWareHouseResponse.builder()
                            .orderId(orderRequest.getOrderId())
                                    .wareHouseId(wareHouse.getId())
                                            .build();
            orderInWareHouses.add(orderInWareHouse);

            wareHouse.getOrders().add(Order.builder()
                    .orderId(orderRequest.getOrderId())
                    .length(orderRequest.getLength())
                    .width(orderRequest.getWidth())
                    .height(orderRequest.getHeight())
                    .build());

            var currentVolume = wareHouse.getVolume();

            wareHouse.setVolume(assignVolume(currentVolume, orderRequest.getWidth(), orderRequest.getLength()));

            inventoryRepository.save(wareHouse);
        }

        return orderInWareHouses;
    }

    private Volume assignVolume(Volume currentVolume, double width, double length){
        return  Volume.builder()
                .width(currentVolume.getWidth() - width)
                .length(currentVolume.getLength() - length)
                .height(currentVolume.getHeight())
                .build();
    }


    @Transactional
    public String releaseBulkOrders(List<String> releasedOrders){

        List<String> orderIds = new ArrayList<>();
        releasedOrders.forEach(releasedOrder -> orderIds.add(releaseOrder(releasedOrder)));
        return String.join(", ", orderIds);
    }


    @Override
    public String releaseOrder(String orderId){

        var wareHouse = inventoryRepository.findByOrderId(orderId).orElseThrow(()-> new NotFoundException("Order could not found with warehouse"));
        log.info(wareHouse.getId());
        Order order = wareHouse.getOrders().stream()
                .filter(orderedFilter-> orderedFilter.getOrderId().equals(orderId))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Order not found in warehouse"));

        var currentVolume = wareHouse.getVolume();


        Volume newVolume = Volume.builder()
                .width(currentVolume.getWidth() + order.getWidth())
                .length(currentVolume.getLength() + order.getLength())
                .height(currentVolume.getHeight())
                .build();

        wareHouse.getOrders().remove(order);
        wareHouse.setVolume(newVolume);

        inventoryRepository.save(wareHouse);

        return orderId;
    }
    private Order findOrderInWareHouse(WareHouse warehouse, String id){
        return warehouse.getOrders()
                .stream()
                .filter( order -> order.getOrderId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Order could not found"));
    }


    private WareHouse findAvailableWareHouse(OrderRequest order){
        return inventoryRepository.findAvailableSpace(order.getHeight(),
                        order.getLength(),
                        order.getWidth(),
                        order.getWeight()).orElse(null);
    }

    private WareHouse findWareHouseById(String id){
        return inventoryRepository.findById(id).orElseThrow(()->new NotFoundException("Ware house could not found"));
    }
}