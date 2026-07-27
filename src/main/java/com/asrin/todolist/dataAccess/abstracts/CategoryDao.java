package com.asrin.todolist.dataAccess.abstracts;


import com.asrin.todolist.entities.concretes.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryDao extends JpaRepository<Category,Integer>{
}
