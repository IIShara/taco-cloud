package com.example.taco_cloud.data;

import org.springframework.data.repository.CrudRepository;

import com.example.taco_cloud.model.TacoOrder;

public interface OrderRepository extends CrudRepository<TacoOrder, Long> {
    TacoOrder save(TacoOrder order);
}
