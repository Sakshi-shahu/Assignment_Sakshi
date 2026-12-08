package com.ampta.controller;

import com.ampta.dto.*;
import com.ampta.service.impl.SuperAdminService;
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
@RequestMapping("/super-admin")
public class SuperAdminController {

    private final SuperAdminService superAdminService;

    @PostMapping("/admins")
    public ResponseEntity<ApiResponse<?>> createAdmin(@Valid @RequestBody UserRequest request){
        log.info("REST request to create admin with name: {}", request.getName());
        UserResponse response = superAdminService.createAdmin(request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Admin created successfully", response), HttpStatus.CREATED);
    }

    @GetMapping("/admins")
    public ResponseEntity<ApiResponse<?>> getAllAdmins(){
        log.info("REST request to get all admins");
        List<UserResponse> response = superAdminService.getAllAdmins();
        return ResponseEntity.ok(new ApiResponse<>(true, "Admins retrieved successfully", response));
    }

    @GetMapping("/admins/{id}")
    public ResponseEntity<ApiResponse<?>> getUserById(@PathVariable String id){
        log.info("REST request to get admin by ID: {}", id);
        UserResponse response = superAdminService.getAdminById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Admin retrieved successfully", response));
    }

    @PutMapping("/admins/{id}")
    public ResponseEntity<ApiResponse<?>> updateUser(@PathVariable String id, @Valid @RequestBody UserRequest request){
        log.info("REST request to update admin with ID: {}", id);
        UserResponse response = superAdminService.updateAdmin(id, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Admin updated successfully", response));
    }

    @DeleteMapping("/admins/{id}")
    public ResponseEntity<ApiResponse<?>> deleteUser(@PathVariable String id){
        log.info("REST request to delete admin with ID: {}", id);
        superAdminService.deleteAdmin(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Admin deleted successfully",null));
    }

    @PostMapping("/admins/{id}/change-status")
    public ResponseEntity<ApiResponse<?>> updateActiveStatus(@PathVariable String id, @RequestParam boolean status){
        log.info("REST request to change active status of admin ID: {}", id);
        superAdminService.updateAdminActiveStatus(id, status);
        return ResponseEntity.ok(new ApiResponse<>(true, "Active status changed successfully", 1));
    }

    @PostMapping("/roles")
    public ResponseEntity<ApiResponse<?>> createRole(@Valid @RequestBody RoleRequest request){
        log.info("REST request to create role with name: {}", request.getName());
        RoleResponse response = superAdminService.createRole(request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Role created successfully", response), HttpStatus.CREATED);
    }

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<?>> getAllUsers(){
        log.info("REST request to get all users");
        List<UserResponse> response = superAdminService.getAllUsers();
        return ResponseEntity.ok(new ApiResponse<>(true, "Users retrieved successfully", response));
    }

    @GetMapping("/trainers")
    public ResponseEntity<ApiResponse<?>> getAllTrainers(){
        log.info("REST request to get all trainers");
        List<UserResponse> response = superAdminService.getAllTrainers();
        return ResponseEntity.ok(new ApiResponse<>(true, "Trainers retrieved successfully", response));
    }

    @GetMapping("/students")
    public ResponseEntity<ApiResponse<?>> getAllStudents(){
        log.info("REST request to get all students");
        List<UserResponse> response = superAdminService.getAllStudents();
        return ResponseEntity.ok(new ApiResponse<>(true, "Students retrieved successfully", response));
    }

    @GetMapping("/roles")
    public ResponseEntity<ApiResponse<?>> getAllRoles(){
        log.info("REST request to get all roles");
        List<RoleResponse> response = superAdminService.getAllRoles();
        return ResponseEntity.ok(new ApiResponse<>(true, "Roles retrieved successfully", response));
    }

    @GetMapping("/roles/{id}")
    public ResponseEntity<ApiResponse<?>> getRoleById(@PathVariable Long id){
        log.info("REST request to get role by ID: {}", id);
        RoleResponse response = superAdminService.getRoleById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Role retrieved successfully", response));
    }
}
