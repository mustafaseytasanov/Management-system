package ru.mustafa.management_system.exception;

/**
 * Class TaskException.
 * @author Mustafa
 * @version 1.0.
 */
public class TaskException extends RuntimeException {

    /**
     * Constructor TaskException.
     * @param message message of exception.
     */
    public TaskException(String message) {
        super(message);
    }
}
