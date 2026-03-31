package ru.mustafa.management_system.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.mustafa.management_system.model.TaskStatus;
import ru.mustafa.management_system.model.User;

/**
 * Class TaskWithAllFieldsDTO.
 * @author Mustafa
 * @version 1.0.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskWithAllFieldsDTO {
    private Long id;
    private String name;
    private String username;
    private String description;
    private TaskStatus status;
}
