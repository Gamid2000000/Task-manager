package com.example.TaskManager1.Servise;

import com.example.TaskManager1.Model.Person;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public interface PersonService {
    Person save(Person person);
    List<Person> findAll();
    Optional<Person> findById(Long id);
    Person update(Long id, Person updatedPerson);
    void delete(Long id);
}

