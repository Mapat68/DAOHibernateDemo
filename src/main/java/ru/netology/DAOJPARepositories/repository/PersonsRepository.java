package ru.netology.DAOJPARepositories.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.DAOJPARepositories.entity.Persons;


import java.util.List;
import java.util.Optional;


@Repository
public interface PersonsRepository extends JpaRepository<Persons, Long> {
    List<Persons> findByCity(String city);

    List<Persons> findByAgeLessThanOrderByAge(int age);

    Optional<Persons> findByNameAndSurname(String name, String surname);
}
