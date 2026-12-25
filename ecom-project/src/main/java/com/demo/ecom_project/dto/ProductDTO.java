package com.demo.ecom_project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class ProductDTO {
    public Integer id;
    public String name;
    public String description;
    public String brand;
    public BigDecimal price;
    public Integer quantity;
    public String category;
    public Boolean availability;
    public Date releaseDate;
    public String imageName;
    public String imageType;
    public byte[] imageData;
}
