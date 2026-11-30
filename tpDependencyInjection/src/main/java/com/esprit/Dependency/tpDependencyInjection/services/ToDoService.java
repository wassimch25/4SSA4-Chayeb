package com.esprit.Dependency.tpDependencyInjection.services;

import com.esprit.Dependency.tpDependencyInjection.dao.IToDoDao;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

/*
 * Question 2 : @Service pour enregistrer la classe de service dans le conteneur IoC Spring.
 *
 * Rappel des configurations possibles :
 *  - Question 3 : @Qualifier("toDoDao2")  -> cours UML
 *  - Question 4 : @Qualifier("toDoDao")   -> cours Spring
 *  - Question 5 : @Primary sur ToDoDao    -> cours Spring
 *  - Question 6 : injection par le nom (paramètre "toDoDao")
 */
@Service
public class ToDoService {

    private final IToDoDao toDoDao;

    public ToDoService(@Qualifier("toDoDao") IToDoDao toDoDao) {
        this.toDoDao = toDoDao;
    }

    public List<String> getCoursesList() {
        return toDoDao.getCoursesList();
    }
}
