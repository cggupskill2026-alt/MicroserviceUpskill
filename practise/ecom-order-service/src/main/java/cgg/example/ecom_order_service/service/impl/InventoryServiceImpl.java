package cgg.example.ecom_order_service.service.impl;

import java.util.concurrent.CompletableFuture;

import org.springframework.http.ResponseEntity;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import cgg.example.ecom_order_service.client.InventoryClient;
import cgg.example.ecom_order_service.dto.Product;
import cgg.example.ecom_order_service.service.InventoryService;
import feign.FeignException;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {

	private final InventoryClient inventoryClient;
	
	@Override
//	@Retryable(retryFor = RuntimeException.class ,maxAttempts=3,backoff=@Backoff(delay=2000))
//	@RateLimiter(name="inventoryService",fallbackMethod="inventoryServiceFallback")
//	@CircuitBreaker(name="circuitBreakerInventoryService",fallbackMethod="circuitBreakerInventoryServiceFallback")
//	@TimeLimiter(name="timeLimiterInventoryService",fallbackMethod="timeLimiterInventoryServiceFallback")
	@Bulkhead(name="bulkheadThreadPoolInventoryService",type=Bulkhead.Type.THREADPOOL,fallbackMethod="bulkheadFallbackMethod")
	public CompletableFuture<Product> getInventory(Long productId) {
		log.info("Calling Inventory Service for ProductId "+productId+" | Thread "+Thread.currentThread().getName());
//		Product product=inventoryClient.getInventory(productId);
//		return product;
//		return CompletableFuture.supplyAsync(()->inventoryClient.getInventory(productId));
		return CompletableFuture.completedFuture(inventoryClient.getInventory(productId));
	}
	
	@Recover
    public Product recoverGetInventory(FeignException ex, long productId) {
        log.warn("All retry attempts failed for productId {}", productId, ex);
        return new Product(productId,0); // Or a fallback Product object; then OrderServiceImpl sees inventory == null -> "Product Out of Stock"
    }

	public CompletableFuture<Product> bulkheadFallbackMethod(Long productId,Throwable throwable) {
		log.info("Fallback method called for productId "+productId+" | Reason: "+throwable.getClass().getSimpleName());
		return CompletableFuture.completedFuture(new Product(productId,0));
//		return new Product(productId,0);
		
	}
}
