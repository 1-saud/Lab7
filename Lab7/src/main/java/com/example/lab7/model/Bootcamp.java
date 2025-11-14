package com.example.lab7.model;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Bootcamp {
    @NotEmpty(message = "id must not be empty")
    private String id;

    @NotEmpty(message = "name must not be empty")
    private String name;

    @NotNull(message = "startDate must not be null")
    @FutureOrPresent(message = "startDate must be today or future")
    private LocalDate startDate;

    @NotNull(message = "endDate must not be null")
    @FutureOrPresent(message = "endDate must be today or future")
    private LocalDate endDate;

}
