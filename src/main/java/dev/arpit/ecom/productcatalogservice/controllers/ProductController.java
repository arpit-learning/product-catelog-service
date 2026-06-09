package dev.arpit.ecom.productcatalogservice.controllers;


import dev.arpit.ecom.productcatalogservice.dtos.ProductRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductResponseDTO;
import dev.arpit.ecom.productcatalogservice.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

  @Autowired
  private IProductService productService;

  @GetMapping("/products")
  public List<ProductResponseDTO> getAllProducts() {
    return null;
  }

  @GetMapping("/products/{id}")
  public ProductResponseDTO getProductById(@PathVariable("id") String id) {
    return null;
  }

  @PostMapping("/products")
  public ProductResponseDTO createProduct(@RequestBody ProductRequestDTO productRequestDTO) {
    return null;
  }

  @PutMapping("/products/{id}")
  public ProductResponseDTO updateProduct(@PathVariable("id") String id, @RequestBody ProductRequestDTO productRequestDTO) {
    return null;
  }

  @PatchMapping("/products/{id}")
  public ProductResponseDTO patchProduct(@PathVariable("id") String id, @RequestBody ProductRequestDTO productRequestDTO) {
    return null;
  }
}
