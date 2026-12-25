package com.demo.ecom_project.service;

import com.demo.ecom_project.dto.ProductDTO;
import com.demo.ecom_project.mapper.ProductMapper;
import com.demo.ecom_project.model.Product;
import com.demo.ecom_project.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    @Autowired
    ProductMapper productMapper;


    public List<ProductDTO> getAllProducts() {
        List<Product> products = productRepo.findAll();
        return productMapper.mapDTOToEntityList(products);
    }

    public ProductDTO getProductById(int id) {
        Product product = productRepo.findById(id).orElse(null);
        if(product != null){
            return productMapper.mapEntityToDto(product);
        }
        return null;
    }

    public ProductDTO addProduct(ProductDTO productDTO, MultipartFile file) throws IOException {
        return productMapper.mapEntityToDto(productRepo.save(productMapper.mapDtoToEntityWithFile(productDTO,file)));
    }

    public ProductDTO updateProduct(int productId, ProductDTO productDTO, MultipartFile multipartFile) throws IOException {
        return productMapper.mapEntityToDto(productRepo.save(productMapper.mapDtoToEntityWithFile(productDTO,multipartFile)));
    }

    public void deleteProduct(int productId) {
        productRepo.deleteById(productId);
    }

    public List<ProductDTO> searchProduct(String keyword) {
        return productMapper.mapDTOToEntityList(productRepo.searchProducts(keyword));
    }
}
