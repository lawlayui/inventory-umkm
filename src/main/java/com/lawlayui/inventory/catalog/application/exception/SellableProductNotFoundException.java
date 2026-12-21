package com.lawlayui.inventory.catalog.application.exception;

public class SellableProductNotFoundException extends RuntimeException{
    public SellableProductNotFoundException(String msg) {
        super(msg);
    }
}
