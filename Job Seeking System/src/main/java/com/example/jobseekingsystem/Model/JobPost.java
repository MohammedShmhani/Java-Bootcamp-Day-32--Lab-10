package com.example.jobseekingsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Title cannot be null")
    @Size(min = 5, message = "Title must be more than 4 characters")
    @Column(nullable = false, length = 100)
    private String title;

    @NotNull(message = "Description cannot be null")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @NotNull(message = "Location cannot be null")
    @Column(nullable = false, length = 100)
    private String location;

    @NotNull(message = "Salary cannot be null")
    @Min(value = 0, message = "Salary must be a non-negative number")
    @Column(nullable = false)
    private Double salary;

    @Column(name = "posting_date")
    private LocalDate postingDate;


}
