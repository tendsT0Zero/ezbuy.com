package com.ezbuy.com.ezbuy.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    String resourceName;
    String field;
    String fieldName;
    Long fieldId;

    public ResourceNotFoundException(){}
    public ResourceNotFoundException(String resourceName,String field,String fieldName){
        super(String.format("%s is not found with %s : %s",resourceName,fieldName,field));
        this.field=field;
        this.fieldName=fieldName;
        this.resourceName=resourceName;
    }
    public ResourceNotFoundException(String resourceName,String fieldName,Long fieldId){
        super(String.format("%s is not found with %s : %d",resourceName,fieldName,fieldId));
        this.resourceName=resourceName;
        this.fieldName=fieldName;
        this.fieldId=fieldId;
    }
}
