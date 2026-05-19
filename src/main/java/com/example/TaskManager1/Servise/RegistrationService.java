package com.example.TaskManager1.Servise;

import com.example.TaskManager1.Model.Person;
import com.example.TaskManager1.Repo.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private PersonRepository personRepository;
    @Autowired
    public RegistrationService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public void register(Person person) {
        personRepository.save(person);
    }
}
