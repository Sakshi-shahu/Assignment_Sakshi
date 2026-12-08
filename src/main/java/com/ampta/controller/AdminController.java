package com.ampta.controller;

import com.ampta.dto.*;
import com.ampta.service.RoleService;
import com.ampta.service.UserService;
import com.ampta.service.impl.AdminService;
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
@RequestMapping("/admins")
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/assignments")
    public ResponseEntity<ApiResponse<?>> createAssignment(@Valid @RequestBody AssignmentRequest request){
        log.info("REST request to create assignment with title: {}", request.getTitle());
        AssignmentResponse response = adminService.createAssignment(request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Assignment created successfully", response), HttpStatus.CREATED);
    }

    @GetMapping("/assignments/{id}")
    public ResponseEntity<ApiResponse<?>> getAssignmentById(@PathVariable String id){
        log.info("REST request to get assignment with ID: {}", id);
        AssignmentResponse response = adminService.getAssignmentById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Assignment retrieved successfully", response));
    }

    @GetMapping("/assignments")
    public ResponseEntity<ApiResponse<?>> getAllAssignments(){
        log.info("REST request to get all assignments");
        List<AssignmentResponse> response = adminService.getAllAssignments();
        return ResponseEntity.ok(new ApiResponse<>(true, "Assignments retrieved successfully", response));
    }

    @PutMapping("/assignments/{id}")
    public ResponseEntity<ApiResponse<?>> updateAssignment(@PathVariable String id, @Valid @RequestBody AssignmentRequest request){
        log.info("REST request to update assignment with ID: {}", id);
        AssignmentResponse response = adminService.updateAssignment(id, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Assignment updated successfully", response));
    }

    @DeleteMapping("/assignments/{id}")
    public ResponseEntity<ApiResponse<?>> deleteAssignment(@PathVariable String id){
        log.info("REST request to delete assignment with ID: {}", id);
        adminService.deleteAssignment(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Assignment deleted successfully", null));
    }

    @PatchMapping("/assignments/{id}/students")
    public ResponseEntity<ApiResponse<?>> addStudentsToAssignment(@PathVariable String id, @RequestBody List<String> studentIds){
        log.info("REST request to add students to assignment with ID: {}", id);
        AssignmentResponse response = adminService.addMultipleStudentsToAssignment(id, studentIds);
        return ResponseEntity.ok(new ApiResponse<>(true, "Students are added successfully", response));
    }


    @PostMapping("/trainers")
    public ResponseEntity<ApiResponse<?>> createTrainer(@Valid @RequestBody UserRequest request){
        log.info("REST request to create trainer with name: {}", request.getName());
        UserResponse response = adminService.createTrainer(request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Trainer created successfully", response), HttpStatus.CREATED);
    }

    @PostMapping("/students")
    public ResponseEntity<ApiResponse<?>> createStudent(@Valid @RequestBody UserRequest request){
        log.info("REST request to create student with name: {}", request.getName());
        UserResponse response = adminService.createStudent(request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Student created successfully", response), HttpStatus.CREATED);
    }

    @GetMapping("/trainers/{id}")
    public ResponseEntity<ApiResponse<?>> getTrainerById(@PathVariable String id){
        log.info("REST request to get trainer by ID: {}", id);
        UserResponse response = adminService.getTrainerById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Trainer retrieved successfully", response));
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<ApiResponse<?>> getStudentById(@PathVariable String id){
        log.info("REST request to get student by ID: {}", id);
        UserResponse response = adminService.getStudentById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Student retrieved successfully", response));
    }

    @PutMapping("/trainers/{id}")
    public ResponseEntity<ApiResponse<?>> updateTrainer(@PathVariable String id, @Valid @RequestBody UserRequest request){
        log.info("REST request to update trainer with ID: {}", id);
        UserResponse response = adminService.updateTrainer(id, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Trainer updated successfully", response));
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<ApiResponse<?>> updateStudent(@PathVariable String id, @Valid @RequestBody UserRequest request){
        log.info("REST request to update student with ID: {}", id);
        UserResponse response = adminService.updateStudent(id, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Student updated successfully", response));
    }

    @PatchMapping("/trainers/{id}/change-status")
    public ResponseEntity<ApiResponse<?>> updateTrainerActiveStatus(@PathVariable String id, @RequestParam boolean status){
        log.info("REST request to change active status of trainer ID: {}", id);
        adminService.changeTrainerActiveStatus(id, status);
        return ResponseEntity.ok(new ApiResponse<>(true, "Active status changed successfully", 1));
    }

    @PatchMapping("/students/{id}/change-status")
    public ResponseEntity<ApiResponse<?>> updateStudentActiveStatus(@PathVariable String id, @RequestParam boolean status){
        log.info("REST request to change active status of student ID: {}", id);
        adminService.changeStudentActiveStatus(id, status);
        return ResponseEntity.ok(new ApiResponse<>(true, "Active status changed successfully", 1));
    }

    @GetMapping("/trainers")
    public ResponseEntity<ApiResponse<?>> getAllTrainers(){
        log.info("REST request to get all trainers");
        List<UserResponse> response = adminService.getAllTrainers();
        return ResponseEntity.ok(new ApiResponse<>(true, "Trainers retrieved successfully", response));
    }

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<?>> getAllStudents(){
        log.info("REST request to get all students");
        List<UserResponse> response = adminService.getAllStudents();
        return ResponseEntity.ok(new ApiResponse<>(true, "Students retrieved successfully", response));
    }


}
