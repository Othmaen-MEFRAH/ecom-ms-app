package org.example.billingservice.model;

import lombok.*;
import org.springframework.context.annotation.Bean;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor @Builder
public class Product {
    private String id;
    private String name;
    private Double price;
    private int quantity;
}
