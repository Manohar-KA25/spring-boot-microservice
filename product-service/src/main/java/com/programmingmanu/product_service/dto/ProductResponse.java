package com.programmingmanu.product_service.dto;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse{
   private String id;
    private String name;
    private String description;
    private BigDecimal price;
}
