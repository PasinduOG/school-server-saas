package edu.icet.saas.exception;

public class ProvinceNotFoundException extends RuntimeException {
    public ProvinceNotFoundException(String message){
        super(message);
    }
}