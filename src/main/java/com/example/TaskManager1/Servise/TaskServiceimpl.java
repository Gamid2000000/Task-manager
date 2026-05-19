package com.example.TaskManager1.Servise;

import com.example.TaskManager1.DTO.TaskDTO;
import com.example.TaskManager1.Model.Task;

import java.util.List;

public interface TaskServiceimpl
{
    Task createTask(TaskDTO dto, String username);
    List<Task> getAllTasks();
    Task getTaskById(Long id);
    void deleteTask(Long id);
    List<Task> getTasksByUser(Long userId);
}
