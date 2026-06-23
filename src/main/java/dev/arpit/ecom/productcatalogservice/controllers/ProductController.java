package dev.arpit.ecom.productcatalogservice.controllers;

import dev.arpit.ecom.productcatalogservice.dtos.ProductRequestDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ProductResponseDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ResponseDto;
import dev.arpit.ecom.productcatalogservice.dtos.ResponseMetaDto;
import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.exceptions.ErrorCode;
import dev.arpit.ecom.productcatalogservice.mappers.ProductMappers;
import dev.arpit.ecom.productcatalogservice.models.Product;
import dev.arpit.ecom.productcatalogservice.services.IProductService;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

  @Autowired
  @Qualifier("storage")
  private IProductService productService;

  @GetMapping
  public ResponseEntity<ResponseDto<List<ProductResponseDTO>>> getAllProducts() {
    @NonNull List<Product> products = productService.getAll();

    ResponseDto<List<ProductResponseDTO>> responseDto = new ResponseDto<>();

    if (products.isEmpty()) {
      ResponseMetaDto responseMetaDto = new ResponseMetaDto();
      responseMetaDto.setErrorCode(ErrorCode.FAILURE);
      responseMetaDto.setMessage("No products found");
      responseMetaDto.setDisplayMessage("No products found");
      responseDto.setMeta(responseMetaDto);

      return new ResponseEntity<>(
          responseDto,
          HttpStatus.NOT_FOUND
      );
    }

    ResponseMetaDto responseMetaDto = new ResponseMetaDto();
    responseMetaDto.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDto.setMessage("Products successfully fetched with size being" + products.size());
    responseMetaDto.setDisplayMessage("Products Successfully fetched");
    responseDto.setMeta(responseMetaDto);
    responseDto.setData(
        products
            .stream()
            .map(ProductMappers::getProductResponseDTO)
            .toList()
    );

    return new ResponseEntity<>(
        responseDto,
        HttpStatus.OK
    );
  }

  @GetMapping("/{id}")
  public ResponseEntity<ResponseDto<ProductResponseDTO>> getProductById(@PathVariable("id") Long id) throws BaseException {
    ResponseDto<ProductResponseDTO> responseDto = new ResponseDto<>();

    if (id == null || id <= 0L) {
      ResponseMetaDto responseMetaDto = new ResponseMetaDto();
      responseMetaDto.setErrorCode(ErrorCode.FAILURE);
      responseMetaDto.setMessage("id cannot be null or zero");
      responseMetaDto.setDisplayMessage("Id cannot be null or zero. Please enter a valid id");
      responseDto.setMeta(responseMetaDto);

      return new ResponseEntity<>(
          responseDto,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = productService.getById(id);

    if (product != null) {
      ResponseMetaDto responseMetaDto = new ResponseMetaDto();
      responseMetaDto.setErrorCode(ErrorCode.SUCCESS);
      responseMetaDto.setMessage("Product fetched with id " + product.getId());
      responseMetaDto.setDisplayMessage("Product fetched successfully");
      responseDto.setMeta(responseMetaDto);
      responseDto.setData(ProductMappers.getProductResponseDTO(product));

      return new ResponseEntity<>(
          responseDto,
          HttpStatus.OK
      );
    }

    ResponseMetaDto responseMetaDto = new ResponseMetaDto();
    responseMetaDto.setErrorCode(ErrorCode.FAILURE);
    responseMetaDto.setMessage("Product is null");
    responseMetaDto.setDisplayMessage("Product is null");
    responseDto.setMeta(responseMetaDto);

    return new ResponseEntity<>(
        responseDto,
        HttpStatus.NOT_FOUND
    );
  }

  @PostMapping
  public ResponseEntity<ResponseDto<ProductResponseDTO>> createProduct(@RequestBody ProductRequestDTO productRequestDTO) throws BaseException {
    ResponseDto<ProductResponseDTO> responseDto = new ResponseDto<>();

    Product product = ProductMappers.getProduct(productRequestDTO);
    Product productResp = productService.create(product);

    ResponseMetaDto responseMetaDto = new ResponseMetaDto();
    responseMetaDto.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDto.setMessage("Product created with id " + productResp.getId());
    responseMetaDto.setDisplayMessage("Product created successfully");
    responseDto.setMeta(responseMetaDto);
    responseDto.setData(ProductMappers.getProductResponseDTO(productResp));

    return new ResponseEntity<>(
        responseDto,
        HttpStatus.CREATED
    );
  }

  @PutMapping("/{id}")
  public ResponseEntity<ResponseDto<ProductResponseDTO>> updateProduct(@PathVariable("id") Long id, @RequestBody ProductRequestDTO productRequestDTO)  throws BaseException{
    ResponseDto<ProductResponseDTO> responseDto = new ResponseDto<>();

    if (id == null || id <= 0L) {
      ResponseMetaDto responseMetaDto = new ResponseMetaDto();
      responseMetaDto.setErrorCode(ErrorCode.FAILURE);
      responseMetaDto.setMessage("id cannot be null or zero");
      responseMetaDto.setDisplayMessage("Id cannot be null or zero. Please enter a valid id");
      responseDto.setMeta(responseMetaDto);

      return new ResponseEntity<>(
          responseDto,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = ProductMappers.getProduct(productRequestDTO);
    Product productResp = productService.update(id, product);

    ResponseMetaDto responseMetaDto = new ResponseMetaDto();
    responseMetaDto.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDto.setMessage("Product updated with id " + productResp.getId());
    responseMetaDto.setDisplayMessage("Product updated successfully");
    responseDto.setMeta(responseMetaDto);
    responseDto.setData(ProductMappers.getProductResponseDTO(productResp));

    return new ResponseEntity<>(
        responseDto,
        HttpStatus.OK
    );

  }

  @PatchMapping("/{id}")
  public ResponseEntity<ResponseDto<ProductResponseDTO>> patchProduct(@PathVariable("id") Long id, @RequestBody ProductRequestDTO productRequestDTO) throws BaseException {
    ResponseDto<ProductResponseDTO> responseDto = new ResponseDto<>();

    if (id == null || id <= 0L) {
      ResponseMetaDto responseMetaDto = new ResponseMetaDto();
      responseMetaDto.setErrorCode(ErrorCode.FAILURE);
      responseMetaDto.setMessage("id cannot be null or zero");
      responseMetaDto.setDisplayMessage("Id cannot be null or zero. Please enter a valid id");
      responseDto.setMeta(responseMetaDto);

      return new ResponseEntity<>(
          responseDto,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = ProductMappers.getProduct(productRequestDTO);
    Product productResp = productService.patch(id, product);

    ResponseMetaDto responseMetaDto = new ResponseMetaDto();
    responseMetaDto.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDto.setMessage("Product patched with id " + productResp.getId());
    responseMetaDto.setDisplayMessage("Product patched successfully");
    responseDto.setMeta(responseMetaDto);
    responseDto.setData(ProductMappers.getProductResponseDTO(productResp));

    return new ResponseEntity<>(
        responseDto,
        HttpStatus.OK
    );
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ResponseDto<ProductResponseDTO>> deleteProduct(@PathVariable("id") Long id) throws BaseException {
    ResponseDto<ProductResponseDTO> responseDto = new ResponseDto<>();
    Product product = productService.delete(id);

    ResponseMetaDto responseMetaDto = new ResponseMetaDto();
    responseMetaDto.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDto.setMessage("Product with id " + product.getId() + " delected successfully");
    responseMetaDto.setDisplayMessage("Product deleted successfully");
    responseDto.setMeta(responseMetaDto);
    responseDto.setData(ProductMappers.getProductResponseDTO(product));

    return new ResponseEntity<>(
        responseDto,
        HttpStatus.OK
    );
  }
}
