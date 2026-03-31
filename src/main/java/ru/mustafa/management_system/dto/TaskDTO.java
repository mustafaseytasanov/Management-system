package ru.mustafa.management_system.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Class TaskDTO.
 * @author Mustafa
 * @version 1.0.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {
    @NotNull
    private String name;
    @NotNull
    private String description;
}
