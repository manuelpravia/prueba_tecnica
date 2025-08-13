package com.scotiabank.periferiait.shared.exception;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ErrorDto {
    private String code;
    private int statusCode;
    private String message;
}
