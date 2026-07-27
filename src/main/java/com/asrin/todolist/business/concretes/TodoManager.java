package com.asrin.todolist.business.concretes;

import com.asrin.todolist.business.abstracts.TodoService;
import com.asrin.todolist.core.utilities.results.DataResult;
import com.asrin.todolist.core.utilities.results.Result;
import com.asrin.todolist.core.utilities.results.SuccessDataResult;
import com.asrin.todolist.core.utilities.results.SuccessResult;
import com.asrin.todolist.dataAccess.abstracts.TodoDao;
import com.asrin.todolist.entities.concretes.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TodoManager implements TodoService {

    private TodoDao todoDao;

    @Autowired
    public TodoManager(TodoDao todoDao) {
        this.todoDao = todoDao;
    }

    @Override
    public Result add(Todo todo) {
        this.todoDao.save(todo);
        return new SuccessResult("Görev eklendi!!");
    }
    @Override
    public DataResult<List<Todo>> getAll() {
        return new SuccessDataResult<>(this.todoDao.findAll());
    }

    @Override
    public DataResult<List<Todo>> getByTitle(String title) {
        return new SuccessDataResult<List<Todo>>(this.todoDao.getByTitleContainsIgnoreCase(title), "Görevler listelendi");
    }
}
