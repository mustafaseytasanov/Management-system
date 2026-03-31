package ru.mustafa.management_system.model;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Enum TaskStatus.
 * @author Mustafa
 * @version 1.0.
 */
public enum TaskStatus {
    OPEN,
    ASSIGNED,
    IN_PROGRESS,
    COMPLETED;

    /**
     * Method that convert value to upper case.
     * @param value value.
     * @return Value in upper case.
     */
    @JsonCreator
    public static TaskStatus fromString(String value) {
        return TaskStatus.valueOf(value.toUpperCase());
    }
}
