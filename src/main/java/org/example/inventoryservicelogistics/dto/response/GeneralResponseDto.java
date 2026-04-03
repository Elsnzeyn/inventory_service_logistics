package org.example.inventoryservicelogistics.dto.response;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GeneralResponseDto <T>{
    private String message;
    private T data;
}
