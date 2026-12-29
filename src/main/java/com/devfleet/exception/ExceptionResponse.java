package com.devfleet.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;

@Getter
@AllArgsConstructor
public class ExceptionResponse {

    private Object status;
    private String message;
    private String details;
    private Date date;

}
