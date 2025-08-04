package com.example.jobseekingsystem.Model;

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

    @NotNull(message = "Name cannot be null")
    @Size(min = 5, message = "Name must be more than 4 characters")
    @Pattern(regexp = "^[A-Za-z]+$", message = "Name must contain only alphabetic characters")
    @Column(nullable = false, length = 100)
    private String name;

    @NotNull(message = "Email cannot be null")
    @Email(message = "Email must be a valid format")
    @Column(nullable = false, unique = true)
    private String email;

    @NotNull(message = "Password cannot be null")
    @Column(nullable = false)
    private String password;

    @NotNull(message = "Age cannot be null")
    @Min(value = 22, message = "Age must be greater than 21")
    @Column(nullable = false)
    private Integer age;

    @NotNull(message = "Role cannot be null")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$", message = "Role must be either JOB_SEEKER or EMPLOYER")
    @Column(nullable = false)
    private String role;

}
