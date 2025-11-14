package com.example.lab7.controller;

import com.example.lab7.API.ApiResponse;
import com.example.lab7.model.Bootcamp;
import com.example.lab7.model.Material;
import com.example.lab7.service.BootcampService;
import com.example.lab7.service.MaterialService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/lms")
public class SystemController {
    private BootcampService bootcampService;
    private MaterialService materialService;

    @GetMapping("/bootcamps/get")
    public ResponseEntity<ArrayList<Bootcamp>> getBootcamps() {
        return ResponseEntity.status(200).body(bootcampService.getBootcamps());
    }

    @PostMapping("/bootcamps/add")
    public ResponseEntity<ApiResponse> addBootcamp(@RequestBody @Valid Bootcamp bootcamp,
                                                   Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        bootcampService.addBootcamp(bootcamp);
        return ResponseEntity.status(200).body(new ApiResponse("Bootcamp added"));
    }

    @DeleteMapping("/bootcamps/delete/{id}")
    public ResponseEntity<ApiResponse> deleteBootcamp(@PathVariable String id) {
        boolean deleted = bootcampService.deleteBootcamp(id);
        if (!deleted) {
            return ResponseEntity.status(400).body(new ApiResponse("Bootcamp not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Bootcamp deleted"));
    }


    @GetMapping("/materials/get")
    public ResponseEntity<ArrayList<Material>> getMaterials() {
        return ResponseEntity.status(200).body(materialService.getMaterials());
    }

    @PostMapping("/materials/add")
    public ResponseEntity<ApiResponse> addMaterial(@RequestBody @Valid Material material,
                                                   Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        materialService.addMaterial(material);
        return ResponseEntity.status(200).body(new ApiResponse("Material added"));
    }

    @DeleteMapping("/materials/delete/{id}")
    public ResponseEntity<ApiResponse> deleteMaterial(@PathVariable String id) {
        boolean deleted = materialService.deleteMaterial(id);
        if (!deleted) {
            return ResponseEntity.status(400).body(new ApiResponse("Material not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Material deleted"));
    }
}


