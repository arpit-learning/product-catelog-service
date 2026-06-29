package dev.arpit.ecom.productcatalogservice.dtos;

import dev.arpit.ecom.productcatalogservice.exceptions.ErrorCode;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
public class ResponseMetaDTO {
  private ErrorCode errorCode;
  private Message message;
  private DisplayMessage displayMessage;
}
