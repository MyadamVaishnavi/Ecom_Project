package com.demo.ecom_project.controller;

import com.demo.ecom_project.dto.ProductDTO;
import com.demo.ecom_project.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;
import java.io.IOException;
import java.util.List;

@RequestMapping("/api")
@RestController
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    @Autowired
    ProductService productService;

    @RequestMapping("/")
    public String home() {
        return "Welcome to Home Page!";
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getProducts() {
        log.info("Invoked get call of products");
        List<ProductDTO> productDTOS = productService.getAllProducts();
        log.debug("Processed details of products");
       return new ResponseEntity<>(productDTOS, HttpStatus.OK);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable int id) {
        ProductDTO dto = productService.getProductById(id);
        if(dto != null)
            return new ResponseEntity<>(dto, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping(value = "/product")
    public ResponseEntity<?> addProduct(@RequestPart ProductDTO productDTO,@RequestPart MultipartFile file) {
        try {
            ProductDTO productDTO1 = productService.addProduct(productDTO, file);
            return new ResponseEntity<>(productDTO1, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable int productId) {
        ProductDTO dto = productService.getProductById(productId);
        byte[] image = dto.getImageData();
        if(image != null)
            return ResponseEntity.ok().contentType(MediaType.valueOf(dto.getImageType())).body(image);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }

    @PutMapping("/product/{productId}")
    public ResponseEntity<String> updateProduct(@PathVariable int productId,
                                                @RequestPart ProductDTO productDTO,
                                                @RequestPart MultipartFile multipartFile){
        ProductDTO dto = productService.getProductById(productId);
        if(dto!=null){
            try {
                ProductDTO dto1 = productService.updateProduct(productId, productDTO, multipartFile);
                return new ResponseEntity<>("Updated Successfully", HttpStatus.OK);
            }catch (Exception e){
                return  new ResponseEntity<>("Update Failed",HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }else{
            return  new ResponseEntity<>("InValid productId",HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable int productId){
        ProductDTO dto = productService.getProductById(productId);
        if(dto!=null){
            productService.deleteProduct(productId);
            return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
        }else{
            return  new ResponseEntity<>("InValid productId",HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/product/search")
    public ResponseEntity<List<ProductDTO>> search(@RequestParam String keyword){
        List<ProductDTO> dto = productService.searchProduct(keyword);
        return new ResponseEntity<>(dto,HttpStatus.OK);
    }
}
