package com.lawlayui.inventory.catalog.application.exception;

public class DuplicateItemIdException extends RuntimeException{
    public DuplicateItemIdException(String msg) {
        super(msg);
    }
}
