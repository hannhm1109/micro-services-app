package net.hananenhm.hananenhmbot.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerClient {
    
    @GetMapping("/customers")
    String getAllCustomers();
    
    @GetMapping("/customers/{id}")
    String getCustomerById(@PathVariable Long id);
}
