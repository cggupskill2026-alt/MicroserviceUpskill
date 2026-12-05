package cgg.example.ecom_order_service.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestController
@RefreshScope
public class ConfigController {

	@Value("${app.name}")
	private String appName;
	
	@GetMapping("/config")
	public String getConfig() {
		return "App Name form Config Server: "+appName;
	}
	
}
