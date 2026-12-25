package com.demo.ecom_project.mapper;

import com.demo.ecom_project.dto.ProductDTO;
import com.demo.ecom_project.model.Product;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class ProductMapper {
    public List<ProductDTO> mapDTOToEntityList(List<Product> product) {
        List<ProductDTO> productDTOList = new ArrayList<>();
        for(Product p : product){
            ProductDTO productDTO = new ProductDTO();
            productDTO.setId(p.getId());
            productDTO.setName(p.getName());
            productDTO.setDescription(p.getDescription());
            productDTO.setBrand(p.getBrand());
            productDTO.setPrice(p.getPrice());
            productDTO.setQuantity(p.getQuantity());
            productDTO.setCategory(p.getCategory());
            productDTO.setAvailability(p.getAvailability());
            productDTO.setReleaseDate(p.getReleaseDate());
            productDTOList.add(productDTO);
        }
        return productDTOList;
    }

    public ProductDTO mapEntityToDto(Product product) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setName(product.getName());
        productDTO.setDescription(product.getDescription());
        productDTO.setBrand(product.getBrand());
        productDTO.setPrice(product.getPrice());
        productDTO.setQuantity(product.getQuantity());
        productDTO.setCategory(product.getCategory());
        productDTO.setAvailability(product.getAvailability());
        productDTO.setReleaseDate(product.getReleaseDate());
        productDTO.setImageName(product.getImageName());
        productDTO.setImageType(product.getImageType());
        productDTO.setImageData(product.getImageData());
        return productDTO;
    }
    public Product mapDtoToEntity(ProductDTO productDTO) throws IOException {
        Product product = new Product();
        product.setId(productDTO.getId());
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setBrand(productDTO.getBrand());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        product.setCategory(productDTO.getCategory());
        product.setAvailability(productDTO.getAvailability());
        product.setReleaseDate(productDTO.getReleaseDate());
        return product;
    }

    public Product mapDtoToEntityWithFile(ProductDTO productDTO,MultipartFile file) throws IOException {
        Product product = new Product();
        product.setId(productDTO.getId());
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setBrand(productDTO.getBrand());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        product.setCategory(productDTO.getCategory());
        product.setAvailability(productDTO.getAvailability());
        product.setReleaseDate(productDTO.getReleaseDate());
        product.setImageName(file.getOriginalFilename());
        product.setImageType(file.getContentType());
        product.setImageData(file.getBytes());
        return product;
    }
}
