package com.esprit.Dependency.tpDependencyInjection.dao;

import org.springframework.stereotype.Repository;

import java.util.List;

/*
 * Question 2 : @Repository -> bean "toDoDao2" dans le conteneur IoC.
 * Fournit la liste des cours UML.
 */
@Repository
public class ToDoDao2 implements IToDoDao {

    @Override
    public List<String> getCoursesList() {
        return List.of("diagramme de cas utilisation", "diagramme de classes",
                "diagramme de séquences", "diagramme état transition");
    }
}
