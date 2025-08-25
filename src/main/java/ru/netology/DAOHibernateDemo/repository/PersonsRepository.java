package ru.netology.DAOHibernateDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.DAOHibernateDemo.entity.Persons;

import java.util.List;


@Repository
public interface PersonsRepository extends JpaRepository<Persons, Long> {
    List<Persons> findByCity(String city);
}
