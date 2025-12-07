package org.example.billingservice.fiegn;

import org.example.billingservice.entities.ProductItem;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface InventoryServiceRestClient {
    @GetMapping("/products/{id}")
    ProductItem getProduct(@PathVariable Long id);

}
