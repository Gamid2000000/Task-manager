package com.example.TaskManager1.Controller;

import com.example.TaskManager1.DTO.TaskDTO;
import com.example.TaskManager1.Enum.Status;
import com.example.TaskManager1.Model.Person;
import com.example.TaskManager1.Model.Task;
import com.example.TaskManager1.Repo.PersonRepository;
import com.example.TaskManager1.Servise.PersonService;
import com.example.TaskManager1.Servise.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

@Controller
public class TaskController {
    @Autowired
    TaskService taskService;

    @GetMapping("/tasks")
    public String showTasks(Model model, Authentication authentication) {
        String username = authentication.getName();

        boolean isAdmin = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(role -> role.equals("ROLE_ADMIN"));

        List<Task> allTasks = taskService.getAllTasks();
        List<Task> userTasks = taskService.getTasksByUsername(username);

        model.addAttribute("tasks", allTasks);        // Всегда кладём все задачи
        model.addAttribute("userTasks", userTasks);   // Всегда кладём задачи текущего пользователя
        model.addAttribute("isAdmin", isAdmin);

        return "tasks";
    }


    @PostMapping("/tasks")
    public String createTask(
            @RequestParam String title,
            @RequestParam String status,
            Principal principal
    )
    {
        TaskDTO dto = new TaskDTO();
        dto.setTitle(title);
        dto.setStatus(Status.valueOf(status));;

        taskService.createTask(dto, principal.getName());

        return "redirect:/tasks";  // чтобы обновить список после добавления
    }
    @PostMapping("/tasks/update-status")
    public String updateTaskStatus(@RequestParam Long taskId,
                                   @RequestParam String status,
                                   Authentication authentication) {
        String username = authentication.getName();
        boolean isAdmin = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(role -> role.equals("ROLE_ADMIN"));

        taskService.updateTaskStatus(taskId, status, isAdmin ? null : username);
        return "redirect:/tasks";
    }


}








