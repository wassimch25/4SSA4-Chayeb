package com.esprit.Dependency.tpDependencyInjection.dao;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * Question 2 : @Repository -> bean "toDoDao" dans le conteneur IoC.
 * Question 5 : @Primary donne la priorité à cette implémentation face à ToDoDao2.
 */
@Repository
@Primary
public class ToDoDao implements IToDoDao {

    @Override
    public List<String> getCoursesList() {
        return List.of("Maven", "Dependency Injection", "Spring Data JPA", "Spring AOP");
    }
}
