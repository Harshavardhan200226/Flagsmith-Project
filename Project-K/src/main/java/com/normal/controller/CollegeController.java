package com.normal.controller;

import com.normal.dto.CollegeDTO;
import com.normal.Service.CollegeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colleges")
public class CollegeController {

    private final CollegeService collegeService;

    public CollegeController(CollegeService collegeService) {
        this.collegeService = collegeService;
    }

    @PostMapping
    public ResponseEntity<CollegeDTO> createCollege(@RequestBody CollegeDTO dto) {
        return new ResponseEntity<>(collegeService.createCollege(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CollegeDTO>> getAllColleges() {
        return ResponseEntity.ok(collegeService.getAllColleges());
    }
}
