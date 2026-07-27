package com.asrin.todolist.core.utilities.results;

import com.asrin.todolist.dataAccess.abstracts.TodoDao;

import java.util.List;

public class DataResult<T> extends Result {

    private T data;

    public DataResult(T data, boolean success, String message) {

        super(success, message);
        this.data = data;
    }

    public DataResult(T data, boolean success) {
        super(success);
        this.data = data;
    }

    public T getData() {
        return this.data;
    }

}
