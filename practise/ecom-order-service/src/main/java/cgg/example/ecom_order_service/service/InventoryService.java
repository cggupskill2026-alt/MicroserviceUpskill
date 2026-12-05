package cgg.example.ecom_order_service.service;

import java.util.concurrent.CompletableFuture;

import cgg.example.ecom_order_service.dto.Product;

public interface InventoryService {

	CompletableFuture<Product> getInventory(Long productId);
//	Product getInventory(Long productId);
}
