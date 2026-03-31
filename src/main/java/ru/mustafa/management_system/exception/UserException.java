package ru.mustafa.management_system.exception;

/**
 * Class UserException.
 * @author Mustafa
 * @version 1.0.
 */
public class UserException extends RuntimeException {

    /**
     * Constructor UserException.
     * @param message message of exception.
     */
    public UserException(String message) {
        super(message);
    }
}
