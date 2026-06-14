package dev.arpit.ecom.productcatalogservice.controllers;


import dev.arpit.ecom.productcatalogservice.dtos.ProductRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductResponseDTO;
import dev.arpit.ecom.productcatalogservice.mappers.ProductMappers;
import dev.arpit.ecom.productcatalogservice.models.Product;
import dev.arpit.ecom.productcatalogservice.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

  @Autowired
  private IProductService productService;

  @GetMapping
  public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
    List<Product> products = productService.getAll();

    if (products != null && !products.isEmpty()) {
      return new ResponseEntity<>(
          products.stream().map(ProductMappers::getProductResponseDTO).toList(),
          HttpStatus.OK
      );
    }
    return new ResponseEntity<>(
        null,
        HttpStatus.NOT_FOUND
    );
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable("id") Long id) {
    if (id == null || id <= 0L) {
      return new ResponseEntity<>(
          null,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = productService.getById(id);

    return validateAndReturnResponse(product);
  }

  @PostMapping
  public ResponseEntity<ProductResponseDTO> createProduct(@RequestBody ProductRequestDTO productRequestDTO) {
    Product product = productService.create(ProductMappers.getProduct(productRequestDTO));

    return validateAndReturnResponse(product);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable("id") Long id, @RequestBody ProductRequestDTO productRequestDTO) {
    if (id == null || id <= 0L) {
      return new ResponseEntity<>(
          null,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = productService.update(id, ProductMappers.getProduct(productRequestDTO));

    return validateAndReturnResponse(product);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<ProductResponseDTO> patchProduct(@PathVariable("id") Long id, @RequestBody ProductRequestDTO productRequestDTO) {
    if (id == null || id <= 0L) {
      return new ResponseEntity<>(
          null,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = productService.patch(id, ProductMappers.getProduct(productRequestDTO));

    return validateAndReturnResponse(product);
  }

  @DeleteMapping("/{id}")
  public ProductResponseDTO deleteProduct(@PathVariable("id") String id) {
    return null;
  }

  private ResponseEntity<ProductResponseDTO> validateAndReturnResponse(Product product) {
    if (product != null) {
      return new ResponseEntity<>(
          ProductMappers.getProductResponseDTO(product),
          HttpStatus.OK
      );
    }
    return new ResponseEntity<>(
        null,
        HttpStatus.NOT_FOUND
    );
  }
}
