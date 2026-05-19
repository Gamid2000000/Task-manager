package com.example.TaskManager1.Servise;

import com.example.TaskManager1.Model.Person;
import com.example.TaskManager1.Repo.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Override
    public Person save(Person person) {
        return personRepository.save(person);
    }

    @Override
    public List<Person> findAll() {
        return personRepository.findAll();
    }

    @Override
    public Optional<Person> findById(Long id) {
        return personRepository.findById(id);
    }

    @Override
    public Person update(Long id, Person updatedPerson) {
        Optional<Person> existing = findById(id);

        existing.get().setUsername(updatedPerson.getUsername());
        existing.get().setYearOfBirth(updatedPerson.getYearOfBirth());
        existing.get().setPassword(updatedPerson.getPassword());

        return personRepository.save(existing.get());
    }

    @Override
    public void delete(Long id) {
        personRepository.deleteById(id);
    }
}

