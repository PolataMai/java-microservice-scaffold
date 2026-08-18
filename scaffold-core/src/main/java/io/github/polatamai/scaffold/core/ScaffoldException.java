package io.github.polatamai.scaffold.core;

public final class ScaffoldException extends RuntimeException {

    public ScaffoldException(String message) {
        super(message);
    }

    public ScaffoldException(String message, Throwable cause) {
        super(message, cause);
    }
}
