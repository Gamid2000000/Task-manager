package com.example.TaskManager1.Servise;

import com.example.TaskManager1.Model.Person;
import com.example.TaskManager1.Repo.PersonRepository;
import com.example.TaskManager1.Security.PersonDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PersonDetailsService implements UserDetailsService {

    public final PersonRepository personRepository;

    @Autowired
    public PersonDetailsService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       Optional<Person> person = personRepository.findByUsername(username);

       if (person.isEmpty()) {
           throw new UsernameNotFoundException(username);
       }
       return new  PersonDetails(person.get());
    }
}
