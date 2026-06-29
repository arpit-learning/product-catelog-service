package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class ResponseDTO<T> {
  private T data;
  private ResponseMetaDTO meta;
}
