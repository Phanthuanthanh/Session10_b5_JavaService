package com.example.b5.service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryService {
    public void deductInventory(String orderCode) {
        log.info("Bắt đầu xử lý trừ kho cho mã: {}", orderCode);
        throw new RuntimeException("Inventory Update Failed");
    }
}