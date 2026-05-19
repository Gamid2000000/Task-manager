package com.example.TaskManager1.Servise;

import com.example.TaskManager1.DTO.TaskDTO;
import com.example.TaskManager1.Enum.Status;
import com.example.TaskManager1.Model.Person;
import com.example.TaskManager1.Model.Task;
import com.example.TaskManager1.Repo.PersonRepository;
import com.example.TaskManager1.Repo.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService implements TaskServiceimpl{
    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private PersonRepository personRepository;

    @Transactional
    @Override
    public Task createTask(TaskDTO dto, String username) {
        Person person = personRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setStatus(dto.getStatus());
        task.setPerson(person);

        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).get();
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findByPersonId(userId);
    }

    public List<Task> getTasksByUsername(String username) {
        return taskRepository.findByPersonUsername(username);
    }
    public void updateTaskStatus(Long taskId, String status, String username) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (username != null && !task.getPerson().getUsername().equals(username)) {
            throw new AccessDeniedException("You can't update this task");
        }

        task.setStatus(Status.valueOf(status));
        taskRepository.save(task);
    }



}
