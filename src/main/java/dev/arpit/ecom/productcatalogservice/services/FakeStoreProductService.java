package dev.arpit.ecom.productcatalogservice.services;

import dev.arpit.ecom.productcatalogservice.dtos.FakeStoreProductDTO;
import dev.arpit.ecom.productcatalogservice.mappers.FakeStoreProductDTOMappers;
import dev.arpit.ecom.productcatalogservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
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

@Service
public class FakeStoreProductService implements IProductService {

  @Autowired
  private RestTemplateBuilder restTemplateBuilder;

  @Override
  public List<Product> getAll () {
    ResponseEntity<FakeStoreProductDTO[]> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.GET,
        "https://fakestoreapi.com/products",
        null,
        FakeStoreProductDTO[].class
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      return List.of(fakeStoreProductDTOResponseEntity.getBody()).stream().map(FakeStoreProductDTOMappers::getProduct).toList();
    }
    return null;
  }

  @Override
  public Product getById (Long id) {
    ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.GET,
        "https://fakestoreapi.com/products/{id}",
        null,
        FakeStoreProductDTO.class,
        id
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      return FakeStoreProductDTOMappers.getProduct(fakeStoreProductDTOResponseEntity.getBody());
    }
    return null;
  }

  @Override
  public Product create (Product product) {
    FakeStoreProductDTO requestBody = FakeStoreProductDTOMappers.getFakeStoreProductDTO(product);
    ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.POST,
        "https://fakestoreapi.com/products",
        requestBody,
        FakeStoreProductDTO.class
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      return FakeStoreProductDTOMappers.getProduct(fakeStoreProductDTOResponseEntity.getBody());
    }
    return null;
  }

  @Override
  public Product update (Long id, Product product) {
    FakeStoreProductDTO requestBody = FakeStoreProductDTOMappers.getFakeStoreProductDTO(product);
    ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.PUT,
        "https://fakestoreapi.com/products/{id}",
        requestBody,
        FakeStoreProductDTO.class,
        id
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      return FakeStoreProductDTOMappers.getProduct(fakeStoreProductDTOResponseEntity.getBody());
    }
    return null;
  }

  @Override
  public Product patch (Long id, Product product) {
    FakeStoreProductDTO requestBody = FakeStoreProductDTOMappers.getFakeStoreProductDTO(product);
    ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity = requestForEntity(
        HttpMethod.PATCH,
        "https://fakestoreapi.com/products/{id}",
        requestBody,
        FakeStoreProductDTO.class,
        id
    );

    if (isValidResponse(fakeStoreProductDTOResponseEntity)) {
      return FakeStoreProductDTOMappers.getProduct(fakeStoreProductDTOResponseEntity.getBody());
    }
    return null;
  }

  @Override
  public Product delete (Long id) {
    return null;
  }

  private <T> Boolean isValidResponse(ResponseEntity<T> responseEntity) {
    return responseEntity.hasBody() &&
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
