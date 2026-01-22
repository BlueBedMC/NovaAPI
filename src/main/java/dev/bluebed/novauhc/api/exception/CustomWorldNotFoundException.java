package dev.bluebed.novauhc.api.exception;

public class CustomWorldNotFoundException extends WorldException {
    public CustomWorldNotFoundException() {
        super("Custom World path doesn't exist!");
    }
}
