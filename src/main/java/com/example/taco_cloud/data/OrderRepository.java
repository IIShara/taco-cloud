package com.example.taco_cloud.data;

import com.example.taco_cloud.model.TacoOrder;

public interface OrderRepository {
    TacoOrder save(TacoOrder order);
}
