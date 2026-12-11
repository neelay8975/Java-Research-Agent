package com.example.deepresearch.exception;

/**
 * Base exception for all search‑related errors.
 */
public class SearchException extends RuntimeException {
    public SearchException(String message, Throwable cause) {
        super(message, cause);
    }
}
