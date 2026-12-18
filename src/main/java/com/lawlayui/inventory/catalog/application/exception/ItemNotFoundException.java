package com.lawlayui.inventory.catalog.application.exception;

public class ItemNotFoundException extends RuntimeException{
    public ItemNotFoundException(String msg) {
        super(msg);
    }
}
