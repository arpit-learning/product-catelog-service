package dev.arpit.ecom.productcatalogservice.controllers;

import dev.arpit.ecom.productcatalogservice.dtos.ResponseDTO;
import dev.arpit.ecom.productcatalogservice.dtos.ResponseMetaDTO;
import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.exceptions.ProductAlreadyExistsException;
import dev.arpit.ecom.productcatalogservice.exceptions.ProductDoesNotExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllersAdvice {

  @ExceptionHandler({
      ProductDoesNotExistsException.class
  })
  public ResponseEntity<ResponseDTO<?>> productDoesNotExistException(ProductDoesNotExistsException exception) {
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(exception.getErrorCode());
    responseMetaDTO.setMessage(exception.getMessageObj());
    responseMetaDTO.setDisplayMessage(exception.getDisplayMessageObj());

    ResponseDTO<?> responseDTO = new ResponseDTO<>();
    responseDTO.setMeta(responseMetaDTO);

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.NOT_FOUND
    );
  }

  @ExceptionHandler({
      ProductAlreadyExistsException.class
  })
  public ResponseEntity<ResponseDTO<?>> productAlreadyExistsException(ProductAlreadyExistsException exception) {
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(exception.getErrorCode());
    responseMetaDTO.setMessage(exception.getMessageObj());
    responseMetaDTO.setDisplayMessage(exception.getDisplayMessageObj());

    ResponseDTO<?> responseDTO = new ResponseDTO<>();
    responseDTO.setMeta(responseMetaDTO);

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.CONFLICT
    );
  }

  @ExceptionHandler({
      BaseException.class
  })
  public ResponseEntity<ResponseDTO<?>> handleBaseException(BaseException exception) {
    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(exception.getErrorCode());
    responseMetaDTO.setMessage(exception.getMessageObj());
    responseMetaDTO.setDisplayMessage(exception.getDisplayMessageObj());

    ResponseDTO<?> responseDTO = new ResponseDTO<>();
    responseDTO.setMeta(responseMetaDTO);

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.BAD_REQUEST
    );
  }
}
