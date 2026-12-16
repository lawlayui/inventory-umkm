package com.lawlayui.inventory.inventory.application.exception;

public class ItemNotFoundException extends RuntimeException{
    public ItemNotFoundException(String msg) {
        super(msg);
    }
}
