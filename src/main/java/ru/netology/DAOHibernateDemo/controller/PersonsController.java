package ru.netology.DAOHibernateDemo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.netology.DAOHibernateDemo.entity.Persons;
import ru.netology.DAOHibernateDemo.service.PersonsService;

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
}
