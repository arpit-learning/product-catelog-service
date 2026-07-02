package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.dtos.FakeStoreProductDTO;
import dev.arpit.ecom.productcatalogservice.exceptions.*;
import dev.arpit.ecom.productcatalogservice.mappers.FakeStoreProductDTOMappers;
import dev.arpit.ecom.productcatalogservice.models.Product;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

@Qualifier("fake_store")
@Service("fake_store_product_service")
public class FakeStoreProductService implements IProductService {
  @Autowired
  private RestTemplateBuilder restTemplateBuilder;

  @Override
  public @NonNull List<Product> getAll () {
    ResponseEntity<FakeStoreProductDTO[]> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.GET,
        "https://fakestoreapi.com/products",
        null,
        FakeStoreProductDTO[].class
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      FakeStoreProductDTO[] fakeStoreProductDTOs = fakeStoreProductDTOResponseEntity.getBody();

      if (fakeStoreProductDTOs.length == 0) {
        return List.of();
      }

      return Stream.of(fakeStoreProductDTOs)
          .map(FakeStoreProductDTOMappers::getProduct)
          .toList();
    }

    return List.of();
  }

  @Override
  public @NonNull Product getById (@NonNull UUID id) throws BaseException {
    ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.GET,
        "https://fakestoreapi.com/products/{id}",
        null,
        FakeStoreProductDTO.class,
        id
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      FakeStoreProductDTO fakeStoreProductDTO = fakeStoreProductDTOResponseEntity.getBody();
      if (fakeStoreProductDTO == null) {
        throw new ProductDoesNotExistsException(id);
      }

      return FakeStoreProductDTOMappers.getProduct(fakeStoreProductDTO);
    }

    throw new ProductDoesNotExistsException(id);
  }

  @Override
  public @NonNull Product create (@NonNull Product product) throws BaseException {
    FakeStoreProductDTO requestBody = FakeStoreProductDTOMappers.getFakeStoreProductDTO(product);
    ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.POST,
        "https://fakestoreapi.com/products",
        requestBody,
        FakeStoreProductDTO.class
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      FakeStoreProductDTO fakeStoreProductDTO = fakeStoreProductDTOResponseEntity.getBody();
      if (fakeStoreProductDTO == null) {
        throw new CannotCreateProductException(product.getId());
      }

      return FakeStoreProductDTOMappers.getProduct(fakeStoreProductDTO);
    }

    throw new CannotCreateProductException(product.getId());
  }

  @Override
  public @NonNull Product update (@NonNull UUID id, @NonNull Product product) throws BaseException {
    FakeStoreProductDTO requestBody = FakeStoreProductDTOMappers.getFakeStoreProductDTO(product);
    ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.PUT,
        "https://fakestoreapi.com/products/{id}",
        requestBody,
        FakeStoreProductDTO.class,
        id
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      FakeStoreProductDTO fakeStoreProductDTO = fakeStoreProductDTOResponseEntity.getBody();
      if (fakeStoreProductDTO == null) {
        throw new CannotUpdateProductException(product.getId());
      }

      return FakeStoreProductDTOMappers.getProduct(fakeStoreProductDTO);
    }

    throw new CannotUpdateProductException(product.getId());
  }

  @Override
  public @NonNull Product patch (@NonNull UUID id, @NonNull Product product) throws BaseException {
    FakeStoreProductDTO requestBody = FakeStoreProductDTOMappers.getFakeStoreProductDTO(product);
    ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.PATCH,
        "https://fakestoreapi.com/products/{id}",
        requestBody,
        FakeStoreProductDTO.class,
        id
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      FakeStoreProductDTO fakeStoreProductDTO = fakeStoreProductDTOResponseEntity.getBody();
      if (fakeStoreProductDTO == null) {
        throw new CannotPatchProductException(product.getId());
      }

      return FakeStoreProductDTOMappers.getProduct(fakeStoreProductDTO);
    }

    throw new CannotPatchProductException(product.getId());
  }

  @Override
  public @NonNull Product delete (@NonNull UUID id) throws BaseException {
    ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.DELETE,
        "https://fakestoreapi.com/products/{id}",
        null,
        FakeStoreProductDTO.class,
        id
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      FakeStoreProductDTO fakeStoreProductDTO = fakeStoreProductDTOResponseEntity.getBody();
      if (fakeStoreProductDTO == null) {
        throw new CannotDeleteProductException(id);
      }

      return FakeStoreProductDTOMappers.getProduct(fakeStoreProductDTO);
    }

    throw new CannotDeleteProductException(id);
  }

  private <T> Boolean isValidResponse(ResponseEntity<T> responseEntity) {
    return responseEntity.hasBody() && responseEntity.getBody() != null &&
        (responseEntity.getStatusCode().equals(HttpStatusCode.valueOf(200)) ||
            responseEntity.getStatusCode().equals(HttpStatusCode.valueOf(201)));
  }

  private <T> ResponseEntity<T> requestForEntity(HttpMethod httpMethod, String url, @Nullable Object request, Class<T> responseType, Object... uriVariables) throws RestClientException {
    RestTemplate restTemplate = restTemplateBuilder.build();
    RequestCallback requestCallback = restTemplate.httpEntityCallback(request, responseType);
    ResponseExtractor<ResponseEntity<T>> responseExtractor = restTemplate.responseEntityExtractor(responseType);
    return restTemplate.execute(url, httpMethod, requestCallback, responseExtractor, uriVariables);
  }
}
