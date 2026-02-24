package com.cognizant.HedgeX;
//import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;


@Component
public class ToDoRepository {

    String getAllTodos() {
        return "Todos";
    }

}
