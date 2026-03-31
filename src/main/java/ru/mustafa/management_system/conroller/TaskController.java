package ru.mustafa.management_system.conroller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.mustafa.management_system.dto.TaskDTO;
import ru.mustafa.management_system.dto.TaskWithAllFieldsDTO;
import ru.mustafa.management_system.kafka.KafkaProducerService;
import ru.mustafa.management_system.model.TaskStatus;
import ru.mustafa.management_system.service.TaskService;

/**
 * Class TaskController.
 * @author Mustafa
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;
    private final KafkaProducerService kafkaProducerService;

    /**
     * Constructor TaskController.
     * @param taskService task service.
     * @param kafkaProducerService kafka producer service.
     */
    public TaskController(TaskService taskService, KafkaProducerService kafkaProducerService) {
        this.taskService = taskService;
        this.kafkaProducerService = kafkaProducerService;
    }

    /**
     * Method that handle get-request.
     * @param pageable pageable.
     * @return pageable response of tasks.
     */
    @GetMapping("/all-tasks")
    public ResponseEntity<Page<TaskWithAllFieldsDTO>> getAllTasks(Pageable pageable) {

        Page<TaskWithAllFieldsDTO> pageTasks = taskService
                .getAllTasks(pageable);
        return new ResponseEntity<>(pageTasks, HttpStatus.OK);
    }

    /**
     * Method that handle get-request.
     * @param id task id.
     * @return task.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskWithAllFieldsDTO> getTaskById(@PathVariable Long id) {
        TaskWithAllFieldsDTO taskWithAllFieldsDTO = taskService.getTask(id);
        return new ResponseEntity<>(taskWithAllFieldsDTO, HttpStatus.OK);
    }

    /**
     * Method that handle post-request.
     * @param taskDTO task dto.
     * @return OK-response when task is created.
     */
    @PostMapping("/new-task")
    public ResponseEntity<?> createTask(@Valid @RequestBody TaskDTO taskDTO) {
        taskService.createTask(taskDTO);
        kafkaProducerService.sendMessage("Task is created");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Task is created");
    }

    /**
     * Method that handle patch-request.
     * @param taskId task id.
     * @param userId user id.
     * @return task if task and user exist.
     */
    @PatchMapping("/{taskId}/assign-user/{userId}")
    public ResponseEntity<TaskWithAllFieldsDTO> assignUserForTask(@PathVariable Long taskId,
                                               @PathVariable Long userId) {
        TaskWithAllFieldsDTO taskWithAllFieldsDTO = taskService
                .assignUserForTask(taskId, userId);
        kafkaProducerService.sendMessage("Task is assigned to user");
        return ResponseEntity.status(HttpStatus.OK)
                .body(taskWithAllFieldsDTO);

    }

    /**
     * Method that handle patch-request.
     * @param id task id.
     * @param status new status of task.
     * @return task with updated status.
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskWithAllFieldsDTO> updateStatus(
            @PathVariable Long id,
            @RequestBody String status) {

        TaskWithAllFieldsDTO taskWithAllFieldsDTO = taskService
                .changeStatus(id, TaskStatus.valueOf(
                        status.replace("\"", "")
                ));

        return ResponseEntity.status(HttpStatus.OK).body(taskWithAllFieldsDTO);
    }

}
