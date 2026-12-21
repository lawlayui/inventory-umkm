package com.lawlayui.inventory.exception.response;

public record ErrorResponse(
    Integer statusCode,
    String message
) {}
