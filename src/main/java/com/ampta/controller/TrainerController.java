package com.ampta.controller;

import com.ampta.dto.ApiResponse;
import com.ampta.dto.AssignmentRequest;
import com.ampta.dto.AssignmentResponse;
import com.ampta.service.impl.TrainerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/trainers")
public class TrainerController {

    private final TrainerService trainerService;

    @PostMapping("/assignments")
    public ResponseEntity<ApiResponse<?>> createAssignment(@Valid @RequestBody AssignmentRequest request){
        log.info("REST request to create assignment with title: {}", request.getTitle());
        AssignmentResponse response = trainerService.createAssignment(request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Assignment created successfully", response), HttpStatus.CREATED);
    }

    @GetMapping("/assignments/{id}")
    public ResponseEntity<ApiResponse<?>> getAssignmentById(@PathVariable String id){
        log.info("REST request to get assignment with ID: {}", id);
        AssignmentResponse response = trainerService.getAssignmentById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Assignment retrieved successfully", response));
    }

    @GetMapping("/assignments")
    public ResponseEntity<ApiResponse<?>> getAllAssignments(){
        log.info("REST request to get all assignments");
        List<AssignmentResponse> response = trainerService.getAllAssignments();
        return ResponseEntity.ok(new ApiResponse<>(true, "Assignments retrieved successfully", response));
    }

    @PutMapping("/assignments/{id}")
    public ResponseEntity<ApiResponse<?>> updateAssignment(@PathVariable String id, @Valid @RequestBody AssignmentRequest request){
        log.info("REST request to update assignment with ID: {}", id);
        AssignmentResponse response = trainerService.updateAssignment(id, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Assignment updated successfully", response));
    }

    @DeleteMapping("/assignments/{id}")
    public ResponseEntity<ApiResponse<?>> deleteAssignment(@PathVariable String id){
        log.info("REST request to delete assignment with ID: {}", id);
        trainerService.deleteAssignment(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Assignment deleted successfully", null));
    }

    @PatchMapping("/assignments/{id}/students")
    public ResponseEntity<ApiResponse<?>> addStudentsToAssignment(@PathVariable String id, @RequestBody List<String> studentIds){
        log.info("REST request to add students to assignment with ID: {}", id);
        AssignmentResponse response = trainerService.addStudentsToAssignment(id, studentIds);
        return ResponseEntity.ok(new ApiResponse<>(true, "Students are added successfully", response));
    }
}
