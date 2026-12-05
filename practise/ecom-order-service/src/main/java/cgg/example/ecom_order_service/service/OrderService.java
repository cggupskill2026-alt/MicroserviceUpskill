package cgg.example.ecom_order_service.service;

import java.util.concurrent.ExecutionException;

import cgg.example.ecom_order_service.dto.Product;

public interface OrderService {

//String placeOrder(long productId);
	String placeOrder(long productId) throws InterruptedException,ExecutionException;

void updateOrderStatus(Long orderId, String string);
}
