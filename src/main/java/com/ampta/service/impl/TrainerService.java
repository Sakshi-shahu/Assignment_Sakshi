package com.ampta.service.impl;

import com.ampta.dto.AssignmentRequest;
import com.ampta.dto.AssignmentResponse;
import com.ampta.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainerService {

    private final AssignmentService assignmentService;

    public AssignmentResponse createAssignment(AssignmentRequest request){
        return assignmentService.createAssignment(request);
    }

    public List<AssignmentResponse> getAllAssignments(){
        return assignmentService.getAllAssignments();
    }

    public AssignmentResponse getAssignmentById(String assignmentId){
        return assignmentService.getAssignmentById(assignmentId);
    }

    public AssignmentResponse updateAssignment(String assignmentId, AssignmentRequest request){
        return assignmentService.updateAssignment(assignmentId, request);
    }

    public void deleteAssignment(String assignmentId){
        assignmentService.deleteAssignmentById(assignmentId);
    }

    public AssignmentResponse addStudentsToAssignment(String assignmentId, List<String> studentIds){
        return assignmentService.addMultipleStudents(assignmentId, studentIds);
    }
}
