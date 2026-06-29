package dev.arpit.ecom.productcatalogservice.controllers;

import dev.arpit.ecom.productcatalogservice.dtos.*;
import dev.arpit.ecom.productcatalogservice.exceptions.BaseException;
import dev.arpit.ecom.productcatalogservice.exceptions.ErrorCode;
import dev.arpit.ecom.productcatalogservice.mappers.CategoryMappers;
import dev.arpit.ecom.productcatalogservice.models.Category;
import dev.arpit.ecom.productcatalogservice.services.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/categories")
public class CategoryController {

  @Autowired
  private ICategoryService categoryService;

  @GetMapping
  public ResponseEntity<ResponseDTO<List<CategoryResponseDTO>>> getAllCategories() {
    ResponseDTO<List<CategoryResponseDTO>> responseDTO = new ResponseDTO<>();
    List<Category> categories = categoryService.getAll();

    if (categories.isEmpty()) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NO_CATEGORIES_FOUND);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NO_CATEGORIES_FOUND);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.NOT_FOUND
      );
    }

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.FETCHED_ALL_CATEGORIES.addCustomParam(categories.size()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.FETCHED_ALL_CATEGORIES);
    responseDTO.setMeta(responseMetaDTO);
    responseDTO.setData(
        categories
            .stream()
            .map(CategoryMappers::getCategoryResponseDTO)
            .toList()
    );

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );
  }

  @GetMapping("/{id}")
  public ResponseEntity<ResponseDTO<CategoryResponseDTO>> getCategoryById(@PathVariable("id") UUID id) throws BaseException {
    ResponseDTO<CategoryResponseDTO> responseDTO = new ResponseDTO<>();

    if (id == null) {
      ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
      responseMetaDTO.setErrorCode(ErrorCode.FAILURE);
      responseMetaDTO.setMessage(Message.NULL_CATEGORY_ID);
      responseMetaDTO.setDisplayMessage(DisplayMessage.NULL_CATEGORY_ID);
      responseDTO.setMeta(responseMetaDTO);

      return new ResponseEntity<>(
          responseDTO,
          HttpStatus.BAD_REQUEST
      );
    }

    Category category = categoryService.getById(id);

    ResponseMetaDTO responseMetaDTO = new ResponseMetaDTO();
    responseMetaDTO.setErrorCode(ErrorCode.SUCCESS);
    responseMetaDTO.setMessage(Message.CATEGORY_FETCHED.addCustomParam(category.getId()));
    responseMetaDTO.setDisplayMessage(DisplayMessage.CATEGORY_FETCHED);
    responseDTO.setMeta(responseMetaDTO);
    responseDTO.setData(CategoryMappers.getCategoryResponseDTO(category));

    return new ResponseEntity<>(
        responseDTO,
        HttpStatus.OK
    );
  }
}
