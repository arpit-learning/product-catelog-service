package dev.arpit.ecom.productcatalogservice.controllers;

import dev.arpit.ecom.productcatalogservice.dtos.*;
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
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {

  @Autowired
  @Qualifier("storage")
  private IProductService productService;

  @GetMapping
  public ResponseEntity<ResponseDTO<List<ProductResponseDTO>>> getAllProducts() {
    @NonNull List<Product> products = productService.getAll();

    ResponseDTO<List<ProductResponseDTO>> responseDTO = new ResponseDTO<>();

    if (products.isEmpty()) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NO_PRODUCTS_FOUND);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NO_PRODUCTS_FOUND);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.NOT_FOUND
      );
    }

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.FETCHED_ALL_PRODUCTS.addCustomParam(products.size()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.FETCHED_ALL_PRODUCTS);
    responseDTO.setMeta(responseMetaDTO);
    responseDTO.setData(
        products
            .stream()
            .map(ProductMappers::getProductResponseDTO)
            .toList()
    );

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );
  }

  @GetMapping("/{id}")
  public ResponseEntity<ResponseDTO<ProductResponseDTO>> getProductById(@PathVariable("id") UUID id) throws BaseException {
    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();

    if (id == null) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NULL_PRODUCT_ID);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = productService.getById(id);

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.PRODUCT_FETCHED.addCustomParam(product.getId()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.PRODUCT_FETCHED);
    responseDTO.setMeta(responseMetaDTO);
    responseDTO.setData(ProductMappers.getProductResponseDTO(product));

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );
  }

  @PostMapping
  public ResponseEntity<ResponseDTO<ProductResponseDTO>> createProduct(@RequestBody ProductRequestDTO productRequestDTO) throws BaseException {
    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();

    if (productRequestDTO == null) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NULL_PRODUCT_REQUEST_BODY);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_REQUEST_BODY);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = ProductMappers.getProduct(productRequestDTO);
    Product productResp = productService.create(product);

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.PRODUCT_CREATED.addCustomParam(productResp.getId()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.PRODUCT_CREATED);
    responseDTO.setMeta(responseMetaDTO);
    responseDTO.setData(ProductMappers.getProductResponseDTO(productResp));

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.CREATED
    );
  }

  @PutMapping("/{id}")
  public ResponseEntity<ResponseDTO<ProductResponseDTO>> updateProduct(@PathVariable("id") UUID id, @RequestBody ProductRequestDTO productRequestDTO)  throws BaseException{
    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();

    if (id == null) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NULL_PRODUCT_ID);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.BAD_REQUEST
      );
    }

    if (productRequestDTO == null) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NULL_PRODUCT_REQUEST_BODY);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_REQUEST_BODY);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = ProductMappers.getProduct(productRequestDTO);
    Product productResp = productService.update(id, product);

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.PRODUCT_UPDATED.addCustomParam(productResp.getId()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.PRODUCT_UPDATED);
    responseDTO.setMeta(responseMetaDTO);
    responseDTO.setData(ProductMappers.getProductResponseDTO(productResp));

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );

  }

  @PatchMapping("/{id}")
  public ResponseEntity<ResponseDTO<ProductResponseDTO>> patchProduct(@PathVariable("id") UUID id, @RequestBody ProductRequestDTO productRequestDTO) throws BaseException {
    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();

    if (id == null) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NULL_PRODUCT_ID);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.BAD_REQUEST
      );
    }

    if (productRequestDTO == null) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NULL_PRODUCT_REQUEST_BODY);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_REQUEST_BODY);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = ProductMappers.getProduct(productRequestDTO);
    Product productResp = productService.patch(id, product);

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.PRODUCT_PATCHED.addCustomParam(productResp.getId()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.PRODUCT_PATCHED);
    responseDTO.setMeta(responseMetaDTO);
    responseDTO.setData(ProductMappers.getProductResponseDTO(productResp));

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ResponseDTO<ProductResponseDTO>> deleteProduct(@PathVariable("id") UUID id) throws BaseException {
    ResponseDTO<ProductResponseDTO> responseDTO = new ResponseDTO<>();

    if (id == null) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NULL_PRODUCT_ID);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_PRODUCT_ID);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.BAD_REQUEST
      );
    }

    Product product = productService.delete(id);

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.PRODUCT_DELETED.addCustomParam(product.getId()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.PRODUCT_DELETED);
    responseDTO.setMeta(responseMetaDTO);
    responseDTO.setData(ProductMappers.getProductResponseDTO(product));

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );
  }
}
