package com.ampta.service.impl;

import com.ampta.dto.AssignmentRequest;
import com.ampta.dto.AssignmentResponse;
import com.ampta.dto.UserRequest;
import com.ampta.dto.UserResponse;
import com.ampta.service.AssignmentService;
import com.ampta.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserService userService;
    private final AssignmentService assignmentService;

    public UserResponse createTrainer(UserRequest request){
        return userService.createTrainer(request);
    }

    public UserResponse createStudent(UserRequest request){
        return userService.createStudent(request);
    }

    public UserResponse getTrainerById(String trainerId){
        return userService.getTrainerById(trainerId);
    }

    public UserResponse getStudentById(String studentId){
        return userService.getStudentById(studentId);
    }

    public UserResponse updateTrainer(String trainerId, UserRequest request){
        return userService.updateTrainer(trainerId, request);
    }

    public UserResponse updateStudent(String studentId, UserRequest request){
        return userService.updateStudent(studentId, request);
    }

    public List<UserResponse> getAllTrainers(){
        return userService.getAllTrainers();
    }

    public List<UserResponse> getAllStudents(){
        return userService.getAllStudents();
    }

    public void changeTrainerActiveStatus(String trainerId, boolean status){
        userService.changeTrainerActiveStatus(trainerId, status);
    }

    public void changeStudentActiveStatus(String studentId, boolean status){
        userService.changeStudentActiveStatus(studentId, status);
    }

    public AssignmentResponse createAssignment(AssignmentRequest request){
        return assignmentService.createAssignment(request);
    }

    public AssignmentResponse getAssignmentById(String assignmentId){
        return assignmentService.getAssignmentById(assignmentId);
    }

    public List<AssignmentResponse> getAllAssignments(){
        return assignmentService.getAllAssignments();
    }

    public AssignmentResponse updateAssignment(String assignmentId, AssignmentRequest request){
        return assignmentService.updateAssignment(assignmentId, request);
    }

    public void deleteAssignment(String assignmentId){
        assignmentService.deleteAssignmentById(assignmentId);
    }

    public AssignmentResponse addMultipleStudentsToAssignment(String assignmentId, List<String> studentIds){
        return assignmentService.addMultipleStudents(assignmentId, studentIds);
    }

}
