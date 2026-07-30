package com.asrin.todolist.dataAccess.abstracts;

import com.asrin.todolist.core.utilities.results.Result;
import com.asrin.todolist.entities.concretes.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface TodoDao extends JpaRepository<Todo,Integer>{

    List<Todo> getByTitleContainsIgnoreCase(String title);
    List<Todo> findByUserId(int userId);

}
