package dev.arpit.ecom.productcatalogservice.dtos;

import dev.arpit.ecom.productcatalogservice.exceptions.ErrorCode;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class ResponseMetaDto {
  private ErrorCode errorCode;
  private String message;
  private String displayMessage;
}
