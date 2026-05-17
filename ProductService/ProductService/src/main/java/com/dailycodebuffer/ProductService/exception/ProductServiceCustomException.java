package com.dailycodebuffer.ProductService.exception;

import lombok.Data;

@Data
public class ProductServiceCustomException extends RuntimeException{

    private String errorCode;

    public ProductServiceCustomException(String messgae, String errorCode){
        super(messgae);
        this.errorCode = errorCode;
    }

}
