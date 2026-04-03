package org.example.inventoryservicelogistics.dto.response;

import lombok.*;

import java.time.LocalDateTime;


@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    private String path;
    private String errorCode;
    private int status;
    private LocalDateTime timeStamp;
    private String message;
}
