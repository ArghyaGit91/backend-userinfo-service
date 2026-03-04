package com.techcode.userinfo.exception;

public class CoreErrorHandler {
    public static void handleDataNotFoundException(ErrorResponse errorResponse){
        throw new DataNotFoundException(errorResponse);
    }
}
