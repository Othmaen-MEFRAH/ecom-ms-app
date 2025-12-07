package org.example.billingservice.web;

import org.example.billingservice.entities.Bill;
import org.example.billingservice.fiegn.CustomerServiceRestClient;
import org.example.billingservice.fiegn.InventoryServiceRestClient;
import org.example.billingservice.repository.BillRepository;
import org.example.billingservice.repository.ProductItemRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BillRestController {
    private BillRepository billRepository;
    private ProductItemRepository productItemRepository;
    private CustomerServiceRestClient customerServiceRestClient;
    private InventoryServiceRestClient inventoryServiceRestClient;
    @GetMapping("/bills/{id}")
    public Bill getBillById(Long id) {


    }
}
