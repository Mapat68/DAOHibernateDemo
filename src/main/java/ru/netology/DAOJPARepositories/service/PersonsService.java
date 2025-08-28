package ru.netology.DAOJPARepositories.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.DAOJPARepositories.entity.Persons;
import ru.netology.DAOJPARepositories.repository.PersonsRepository;


import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class PersonsService {

    private final PersonsRepository personRepository;


    public List<Persons> getPersonByCity(String city) {
        return personRepository.findByCity(city);
    }

    public Persons createPerson(Persons person) {
        return personRepository.save(person);
    }

    public Persons getPersonById(Long id) {
        Optional<Persons> optionalPerson = personRepository.findById(id);
        personNotFound(optionalPerson);
        return optionalPerson.get();
    }

    public Persons updatePerson(Long id, Persons person) {
        Optional<Persons> optionalPerson = personRepository.findById(id);
        personNotFound(optionalPerson);
        person.setId(id);
        return personRepository.save(person);
    }

    public void deletePersonById(Long id) {
        personRepository.deleteById(id);
    }

    public List<Persons> getPersonsByAgeLessThanOrderBy(int age) {
        return personRepository.findByAgeLessThanOrderByAge(age);
    }

    public Persons getPersonByNameAndSurname(String name, String surname) {
        Optional<Persons> optionalPerson = personRepository.findByNameAndSurname(name, surname);
        personNotFound(optionalPerson);
        return optionalPerson.get();
    }

    private void personNotFound(Optional<Persons> optionalPerson) {
        if (optionalPerson.isEmpty()) {
            throw new RuntimeException("Person not found");
        }
    }
}
