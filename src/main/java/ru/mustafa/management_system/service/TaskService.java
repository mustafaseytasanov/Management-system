package ru.mustafa.management_system.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.mustafa.management_system.dto.TaskDTO;
import ru.mustafa.management_system.dto.TaskWithAllFieldsDTO;
import ru.mustafa.management_system.model.TaskStatus;

/**
 * Interface TaskService.
 * @author Mustafa
 * @version 1.0.
 */
public interface TaskService {
    /**
     * Creating task.
     * @param taskDTO object of new task;
     */
    void createTask(TaskDTO taskDTO);
    /**
     * Getting task by id.
     * @param id task id.
     * @return TaskWithAllFieldsDTO object
     */
    TaskWithAllFieldsDTO getTask(Long id);
    /**
     * Assigning user for task.
     * @param taskId task id.
     * @param userId user if.
     * @return Updated object.
     */
    TaskWithAllFieldsDTO assignUserForTask(Long taskId, Long userId);
    /**
     * Changing status of task.
     * @param taskId task id.
     * @param status new status.
     * @return updated object of task.
     */
    TaskWithAllFieldsDTO changeStatus(Long taskId, TaskStatus status);
    /**
     * Getting of all tasks.
     * @param pageable pageable.
     * @return pageable response of tasks.
     */
    Page<TaskWithAllFieldsDTO> getAllTasks(Pageable pageable);
}
