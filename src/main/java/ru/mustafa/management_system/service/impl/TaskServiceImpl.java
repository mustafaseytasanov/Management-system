package ru.mustafa.management_system.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mustafa.management_system.dto.TaskDTO;
import ru.mustafa.management_system.dto.TaskWithAllFieldsDTO;
import ru.mustafa.management_system.exception.TaskException;
import ru.mustafa.management_system.exception.UserException;
import ru.mustafa.management_system.model.Task;
import ru.mustafa.management_system.model.TaskStatus;
import ru.mustafa.management_system.model.User;
import ru.mustafa.management_system.repository.TaskRepository;
import ru.mustafa.management_system.repository.UserRepository;
import ru.mustafa.management_system.service.TaskService;

/**
 * Class TaskServiceImpl.
 * @author Mustafa
 * @version 1.0.
 */
@Service
@Transactional(readOnly = true)
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    /**
     * Constructor TaskServiceImpl.
     * @param taskRepository task repository.
     */
    public TaskServiceImpl(TaskRepository taskRepository,
                           UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    /**
     * Getting task by id.
     * @param id task id.
     * @return TaskWithAllFieldsDTO object
     */
    @Override
    public TaskWithAllFieldsDTO getTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskException
                ("Task not found with id: " + id));
        return createDTOObject(task);
    }

    /**
     * Creating task.
     * @param taskDTO object of new task;
     */
    @Override
    @Transactional
    public void createTask(TaskDTO taskDTO) {
        Task task = new Task();
        task.setName(taskDTO.getName());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(TaskStatus.OPEN);
        User user = userRepository.findById(1L)
                .orElseThrow(() -> new UserException
                ("User not found with id: " + 1));
        task.setUser(user);
        taskRepository.save(task);
    }

    /**
     * Assigning user for task.
     * @param taskId task id.
     * @param userId user if.
     * @return Updated object.
     */
    @Override
    @Transactional
    public TaskWithAllFieldsDTO assignUserForTask(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskException
                        ("Task not found with id: " + taskId));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException
                        ("User not found with id: " + userId));
        task.setStatus(TaskStatus.ASSIGNED);
        task.setUser(user);
        taskRepository.save(task);
        return createDTOObject(task);
    }

    /**
     * Changing status of task.
     * @param taskId task id.
     * @param status new status.
     * @return updated object of task.
     */
    @Override
    @Transactional
    public TaskWithAllFieldsDTO changeStatus(Long taskId, TaskStatus status) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskException
                        ("Task not found with id: " + taskId));
        task.setStatus(status);
        taskRepository.save(task);
        return createDTOObject(task);
    }

    /**
     * Getting of all tasks.
     * @param pageable pageable.
     * @return pageable response of tasks.
     */
    @Override
    public Page<TaskWithAllFieldsDTO> getAllTasks(Pageable pageable) {
        Page<Task> pageTasks = taskRepository.findAll(pageable);
        return pageTasks.map(task -> new TaskWithAllFieldsDTO(
                task.getId(),
                task.getName(),
                task.getUser().getUsername(),
                task.getDescription(),
                task.getStatus()
        ));
    }

    /**
     * Converting entity to dto.
     * @param task Task object.
     * @return TaskWithAllFieldsDTO object.
     */
    private TaskWithAllFieldsDTO createDTOObject(Task task) {
        TaskWithAllFieldsDTO taskWithAllFieldsDTO =
                new TaskWithAllFieldsDTO();
        taskWithAllFieldsDTO.setId(task.getId());
        taskWithAllFieldsDTO.setName(task.getName());
        User user = task.getUser();
        if (user == null) {
            taskWithAllFieldsDTO.setUsername(null);
        } else {
            taskWithAllFieldsDTO.setUsername(user.getUsername());
        }
        taskWithAllFieldsDTO.setDescription(task.getDescription());
        taskWithAllFieldsDTO.setStatus(task.getStatus());
        return taskWithAllFieldsDTO;
    }

}
