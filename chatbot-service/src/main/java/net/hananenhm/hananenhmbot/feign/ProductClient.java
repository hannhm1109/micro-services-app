package net.hananenhm.hananenhmbot.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface ProductClient {
    
    @GetMapping("/products")
    String getAllProducts();
    
    @GetMapping("/products/{id}")
    String getProductById(@PathVariable String id);
}
