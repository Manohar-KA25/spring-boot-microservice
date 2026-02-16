package com.programmingmanu.order_service.service;

import java.util.UUID;


import org.springframework.stereotype.Service;

import com.programmingmanu.order_service.dto.OrderLineItemsDto;
import com.programmingmanu.order_service.dto.OrderRequest;
import com.programmingmanu.order_service.model.Order;
import com.programmingmanu.order_service.model.OrderLineItems;
import com.programmingmanu.order_service.repository.OrderRepository;

import lombok.RequiredArgsConstructor;


import java.util.*;

@Service
@RequiredArgsConstructor


public class OrderService {

    private final OrderRepository orderRepository;
   

    public void placeOrder(OrderRequest orderRequest) {
        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());

        List<OrderLineItems> orderLineItems = orderRequest.getOrderLineItemsDtoList()
                .stream()
                .map(this::mapToDto)
                .toList();

        order.setOrderLineItemsList(orderLineItems);
        orderRepository.save(order);


        // Call Inventory Service, and place order if product is in
        // stock
       
    }

    private OrderLineItems mapToDto(OrderLineItemsDto orderLineItemsDto) {
        OrderLineItems orderLineItems = new OrderLineItems();
        orderLineItems.setPrice(orderLineItemsDto.getPrice());
        orderLineItems.setQuantity(orderLineItemsDto.getQuantity());
        orderLineItems.setSkuCode(orderLineItemsDto.getSkuCode());
        return orderLineItems;
    }
}
