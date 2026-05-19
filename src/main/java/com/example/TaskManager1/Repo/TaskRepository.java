package com.example.TaskManager1.Repo;

import com.example.TaskManager1.Model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByPersonId(Long person);
    List<Task> findByPersonUsername(String username);

}
