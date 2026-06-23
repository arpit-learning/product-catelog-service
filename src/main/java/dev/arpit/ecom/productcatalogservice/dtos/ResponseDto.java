package dev.arpit.ecom.productcatalogservice.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class ResponseDto <T> {
  private T data;
  private ResponseMetaDto meta;
}
