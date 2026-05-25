package com.example.b5.service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentService {
    public void processPayment(String orderCode, Double amount) {
        log.info("Thanh toán thành công số tiền {} cho đơn hàng {}", amount, orderCode);
    }
}