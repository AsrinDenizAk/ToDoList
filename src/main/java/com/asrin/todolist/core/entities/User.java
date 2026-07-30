package com.asrin.todolist.core.entities;

import com.asrin.todolist.entities.concretes.Todo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "users")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "todos"})
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "email")
    @Email(message = "Lütfen geçerli bir e-posta adresi giriniz")
    @NotNull(message = "E-posta alanı zorunludur")
    @NotBlank(message = "E-posta alanı boş bırakılamaz")
    private String email;

    @Column(name = "password")
    @NotBlank(message = "Şifre alanı zorunludur")
    @NotNull(message = "Şifre alanı boş bırakılamaz")
    private String password;

    @OneToMany(mappedBy = "user")
    private List<Todo> todos;
}
