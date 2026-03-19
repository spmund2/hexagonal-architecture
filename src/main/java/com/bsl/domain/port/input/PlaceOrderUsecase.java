package com.bsl.domain.port.input;

import com.bsl.domain.dto.FoodOrder;

public interface PlaceOrderUsecase {

    void placeOrder(FoodOrder order);
}
