package com.example.TaskManager1.DTO;

import com.example.TaskManager1.Enum.Status;
import com.example.TaskManager1.Model.Person;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@Builder
public class TaskDTO {
    private String title;
    private Long taskId;
    private Status status;
    private Person person;

    public TaskDTO(String title, Long taskId, Status status, Person person) {
        this.title = title;
        this.taskId = taskId;
        this.status = status;
        this.person = person;
    }

    public TaskDTO() {
    }
}

