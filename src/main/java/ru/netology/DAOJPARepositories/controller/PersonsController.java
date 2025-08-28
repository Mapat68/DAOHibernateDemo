package ru.netology.DAOJPARepositories.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.netology.DAOJPARepositories.entity.Persons;
import ru.netology.DAOJPARepositories.service.PersonsService;


import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/persons")
public class PersonsController {

    private final PersonsService personService;

    @GetMapping("/by-city")
    public List<Persons> getPersonByCity(@RequestParam String city) {
        return personService.getPersonByCity(city);
    }

    @PostMapping("/create")
    public Persons createPerson(@RequestBody Persons person) {
        return personService.createPerson(person);
    }

    @PutMapping("/update/{id}")
    public Persons updatePerson(@PathVariable Long id, @RequestBody Persons person) {
        return personService.updatePerson(id, person);
    }

    @GetMapping("/{id}")
    public Persons getPersonById(@PathVariable Long id) {
        return personService.getPersonById(id);
    }

    @GetMapping("/delete/{id}")
    public void deletePersonById(@PathVariable Long id) {
        personService.deletePersonById(id);
    }

    @GetMapping("/age-GreaterThan")
    public List<Persons> getPersonByAgeLessThanOrderBy(@RequestParam int age) {
        return personService.getPersonsByAgeLessThanOrderBy(age);
    }

    @GetMapping("/by-name-and-surname")
    public Persons getPersonByNameAndSurname(@RequestParam String name, @RequestParam String surname) {
        return personService.getPersonByNameAndSurname(name, surname);
    }
}
