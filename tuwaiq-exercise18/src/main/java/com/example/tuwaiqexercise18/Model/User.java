package com.example.tuwaiqexercise18.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "VARCHAR(20) NOT NULL")
    @NotEmpty(message = "name Cannot be null")
    @Size(min = 5, message = "name length should be more than 4 characters")
    private String name;

    @Column(columnDefinition = "VARCHAR(20) NOT NULL UNIQUE")
    @NotEmpty(message = "username cannot be null")
    @Size(min = 5, message = "username length should be more than 4 characters")
    private String username;

    @Column(columnDefinition = "VARCHAR(255) NOT NULL")
    @NotEmpty(message = "password cannot be null")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$", message = "Password must be at least 8 characters and include uppercase, lowercase, number, and special character")
    private String password;

    @Column(nullable = false, unique = true)
    @NotEmpty(message = "Email cannot be null")
    @Email(message = "Email must be valid")
    private String email;

    @Column(nullable = false, length = 60)
    @Pattern(regexp = "^(user|admin)$", message = "roles are 'user', 'admin' only")
    @NotEmpty(message = "role cannot be empty")
    private String role;

    @Column(nullable = false)
    @NotNull(message = "age cannot be null")
    private Integer age;

}