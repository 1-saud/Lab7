package com.example.lab7.model;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

@Data
@AllArgsConstructor

public class Material {
    @NotEmpty(message = "id must not be empty")
    private String id;

    @NotEmpty(message = "name must not be empty")
    private String name;

    @NotEmpty(message = "content must not be empty")
    private String content;

    @Min(value = 0, message = "amount must be 0 or more")
    private int amount;

}
