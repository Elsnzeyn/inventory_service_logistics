package org.example.inventoryservicelogistics.repository;

import org.example.inventoryservicelogistics.model.Order;
import org.example.inventoryservicelogistics.model.WareHouse;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.Optional;

public interface InventoryRepository extends MongoRepository<WareHouse, String> {

    @Aggregation(pipeline = {"{'$match' : {'volume.height' :  {$gte : ?0}, 'volume.length' :  {$gte : ?1}, 'volume.width' :  {$gte : ?2}, 'maxWeight' :  {$gte : ?3}}}",
            "{'$sort' :  {'volume.width' : 1}}",
            "{'$limit' : 1}"})
    Optional<WareHouse> findAvailableSpace(double height, double length, double width, double weight);

    @Query("{'orders.orderId' :  ?0}")
    Optional<WareHouse> findByOrderId(String id);

    Optional<Order> findOrderById(String id);
}
