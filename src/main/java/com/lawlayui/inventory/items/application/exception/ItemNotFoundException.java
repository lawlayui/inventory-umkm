package com.lawlayui.inventory.items.application.exception;

public class ItemNotFoundException extends RuntimeException{
    public ItemNotFoundException(String msg) {
        super(msg);
    }
}
