package com.example.livestockbackend.controller;

import com.example.livestockbackend.repository.LiveStockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LiveStockController {

    @Autowired
    private LiveStockRepository repository;

    // 🔹 GET ALL LIVESTOCK
    @GetMapping("/livestock")
    public List<Map<String, Object>> getLiveStock() {
        return repository.getAllLiveStock();
    }

    // 🔹 TEST API
    @GetMapping("/test")
    public String test() {
        return "API WORKING";
    }

    // 🔹 ADD LIVESTOCK (IMAGE + DATA)
    @PostMapping("/livestock")
    public ResponseEntity<String> addLiveStock(
            @RequestParam("cattle_unique_id") String cattleId,
            @RequestParam("cattle_type") String type,
            @RequestParam("breed") String breed,
            @RequestParam("gender") String gender,
            @RequestParam("age") String age,
            @RequestParam("image") MultipartFile image
    ) throws IOException {

        // 1️⃣ save image
        String imageName = image.getOriginalFilename();
        Path path = Paths.get("images/" + imageName);
        Files.copy(image.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

        // 2️⃣ save DB
        repository.saveLiveStock(
                cattleId,
                type,
                imageName,
                breed,
                gender,
                age
        );

        return ResponseEntity.ok("Livestock added successfully");
    }
}
