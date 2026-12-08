package com.ampta.service;

import com.ampta.dto.AssignmentRequest;
import com.ampta.dto.AssignmentResponse;

import java.util.List;

public interface AssignmentService {
    AssignmentResponse createAssignment(AssignmentRequest request);
    List<AssignmentResponse> getAllAssignments();
    AssignmentResponse getAssignmentById(String assignmentId);
    AssignmentResponse updateAssignment(String assignmentId, AssignmentRequest request);
    void deleteAssignmentById(String assignmentId);
    AssignmentResponse addMultipleStudents(String assignmentId, List<String> studentsIds);
}
