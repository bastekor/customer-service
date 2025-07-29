package com.example.customer.exception;

/**
 * Custom exception for customer-related errors.
 * This exception extends RuntimeException, making it an unchecked exception
 * that doesn't need to be declared in method signatures.
 */
public class CustomerException extends RuntimeException {

    /**
     * Constructs a new CustomerException with null as its detail message.
     */
    public CustomerException() {
        super();
    }

    /**
     * Constructs a new CustomerException with the specified detail message.
     *
     * @param message the detail message
     */
    public CustomerException(String message) {
        super(message);
    }

    /**
     * Constructs a new CustomerException with the specified detail message and cause.
     *
     * @param message the detail message
     * @param cause the cause
     */
    public CustomerException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new CustomerException with the specified cause.
     *
     * @param cause the cause
     */
    public CustomerException(Throwable cause) {
        super(cause);
    }
}