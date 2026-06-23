package dev.arpit.ecom.productcatalogservice.controllers;

import dev.arpit.ecom.productcatalogservice.dtos.ResponseDto;
import dev.arpit.ecom.productcatalogservice.dtos.ResponseMetaDto;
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
  public <T> ResponseEntity<ResponseDto<T>> productDoesNotExistException(ProductDoesNotExistsException exception) {
    ResponseMetaDto responseMetaDto = new ResponseMetaDto();
    responseMetaDto.setErrorCode(exception.getErrorCode());
    responseMetaDto.setMessage(exception.getMessage());
    responseMetaDto.setDisplayMessage(exception.getDisplayMessage());

    ResponseDto<T> responseDto = new ResponseDto<>();
    responseDto.setMeta(responseMetaDto);

    return new ResponseEntity<>(
        responseDto,
        HttpStatus.NOT_FOUND
    );
  }

  @ExceptionHandler({
      ProductAlreadyExistsException.class
  })
  public <T> ResponseEntity<ResponseDto<T>> productAlreadyExistsException(ProductAlreadyExistsException exception) {
    ResponseMetaDto responseMetaDto = new ResponseMetaDto();
    responseMetaDto.setErrorCode(exception.getErrorCode());
    responseMetaDto.setMessage(exception.getMessage());
    responseMetaDto.setDisplayMessage(exception.getDisplayMessage());

    ResponseDto<T> responseDto = new ResponseDto<>();
    responseDto.setMeta(responseMetaDto);

    return new ResponseEntity<>(
        responseDto,
        HttpStatus.CONFLICT
    );
  }

  @ExceptionHandler({
      BaseException.class
  })
  public <T> ResponseEntity<ResponseDto<T>> handleBaseException(BaseException exception) {
    ResponseMetaDto responseMetaDto = new ResponseMetaDto();
    responseMetaDto.setErrorCode(exception.getErrorCode());
    responseMetaDto.setMessage(exception.getMessage());
    responseMetaDto.setDisplayMessage(exception.getDisplayMessage());

    ResponseDto<T> responseDto = new ResponseDto<>();
    responseDto.setMeta(responseMetaDto);

    return new ResponseEntity<>(
        responseDto,
        HttpStatus.BAD_REQUEST
    );
  }
}
