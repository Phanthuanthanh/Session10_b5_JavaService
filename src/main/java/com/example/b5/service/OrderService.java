package com.example.b5.service;

import com.example.b5.dto.CheckoutRequest;
import com.example.b5.entity.Order;
import com.example.b5.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    @Transactional
    public Order checkout(CheckoutRequest request) {
        Order order = new Order(null, request.getOrderCode(), request.getAmount(), "PENDING");
        order = orderRepository.save(order);
        log.info("Khởi tạo thành công đơn hàng {} (Trạng thái: PENDING)", order.getOrderCode());

        paymentService.processPayment(request.getOrderCode(), request.getAmount());
        inventoryService.deductInventory(request.getOrderCode());

        order.setStatus("SUCCESS");
        return orderRepository.save(order);
    }
}