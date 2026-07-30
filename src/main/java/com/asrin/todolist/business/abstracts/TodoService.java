package com.asrin.todolist.business.abstracts;


import com.asrin.todolist.core.utilities.results.DataResult;
import com.asrin.todolist.core.utilities.results.Result;
import com.asrin.todolist.entities.concretes.Todo;


import java.util.List;

public interface TodoService{

    DataResult<List<Todo>> getAll();

    Result add(Todo todo);

    DataResult<List<Todo>> getByTitle(String title);

    Result delete(int id);

    Result update(Todo todo);

}
