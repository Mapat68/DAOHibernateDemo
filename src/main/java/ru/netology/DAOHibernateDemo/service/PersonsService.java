package ru.netology.DAOHibernateDemo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.netology.DAOHibernateDemo.entity.Persons;
import ru.netology.DAOHibernateDemo.repository.PersonsRepository;


import java.util.List;


@Service
@RequiredArgsConstructor
public class PersonsService {

    private final PersonsRepository personRepository;


    public List<Persons> getPersonByCity(String city) {
        return personRepository.findByCity(city);
    }


}
