package com.bzness.exception;

import org.springframework.stereotype.Component;

@Component
public class ResourceNotFoundException  extends RuntimeException{

    private String resource;
    private String fieldName;
    private String fieldValue;

    public ResourceNotFoundException(String resource, String fieldName, String fieldValue) {
        super(String.format("%s Not Found %s : %s",resource,fieldName,fieldValue));
        this.resource = resource;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }
}
