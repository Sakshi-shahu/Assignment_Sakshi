package com.ampta.service;

import com.ampta.dto.UserRequest;
import com.ampta.dto.UserResponse;
import com.ampta.entity.RoleType;

import java.util.List;

public interface UserService {

    // super admin
    UserResponse createAdmin(UserRequest request);
    List<UserResponse> getAllAdmins();
    UserResponse getAdminById(String adminId);
    UserResponse updateAdmin(String adminId, UserRequest request);
    void deleteAdminById(String adminId);
    void changeAdminActiveStatus(String adminId, boolean status);
    List<UserResponse> getAllTrainers();
    List<UserResponse> getAllStudents();
    List<UserResponse> getAllUsers();

    // admin
    UserResponse createTrainer(UserRequest request);
    UserResponse createStudent(UserRequest request);
    UserResponse updateTrainer(String trainerId, UserRequest request);
    UserResponse updateStudent(String studentId, UserRequest request);
    void changeTrainerActiveStatus(String trainerId, boolean status);
    void changeStudentActiveStatus(String studentId, boolean status);
    UserResponse getTrainerById(String trainerId);
    UserResponse getStudentById(String studentId);

}
