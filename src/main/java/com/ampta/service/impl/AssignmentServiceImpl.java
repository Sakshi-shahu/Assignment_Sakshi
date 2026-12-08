package com.ampta.service.impl;

import com.ampta.dto.AssignmentRequest;
import com.ampta.dto.AssignmentResponse;
import com.ampta.entity.Assignment;
import com.ampta.entity.RoleType;
import com.ampta.entity.Status;
import com.ampta.entity.User;
import com.ampta.exception.ResourceNotFoundException;
import com.ampta.repository.AssignmentRepository;
import com.ampta.repository.UserRepository;
import com.ampta.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public AssignmentResponse createAssignment(AssignmentRequest request) {
        Assignment assignment = modelMapper.map(request, Assignment.class);
        assignment.setAssignedDate(LocalDateTime.now());
        assignment.setStatus(Status.CREATED);
        Assignment savedAssignment = assignmentRepository.save(assignment);
        log.info("Created assignment: {} with ID: {}", savedAssignment.getTitle(), savedAssignment.getAssignmentId());
        return modelMapper.map(savedAssignment, AssignmentResponse.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssignmentResponse> getAllAssignments() {
        return assignmentRepository.findAll()
                .stream()
                .map(assignment -> modelMapper.map(assignment, AssignmentResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public AssignmentResponse getAssignmentById(String assignmentId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found with ID: " + assignmentId));
        return modelMapper.map(assignment, AssignmentResponse.class);
    }

    @Override
    public AssignmentResponse updateAssignment(String assignmentId, AssignmentRequest request) {
        Assignment existingAssignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found with ID: " + assignmentId));
        existingAssignment.setTitle(request.getTitle());
        existingAssignment.setDescription(request.getDescription());
        existingAssignment.setDueDate(request.getDueDate());
        existingAssignment.setMaxMarks(request.getMaxMarks());

        Assignment updatedAssignment = assignmentRepository.save(existingAssignment);
        log.info("Updated assignment ID: {}", updatedAssignment.getAssignmentId());
        return modelMapper.map(updatedAssignment, AssignmentResponse.class);
    }

    @Override
    public void deleteAssignmentById(String assignmentId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found with ID: " + assignmentId));

        assignmentRepository.delete(assignment);
        log.info("Deleted assignment ID: {}", assignmentId);
    }

    @Override
    public AssignmentResponse addMultipleStudents(String assignmentId, List<String> studentsIds) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found with ID: " + assignmentId));

        List<User> students = userRepository.findAllByUserIdInAndRole_Name(studentsIds, RoleType.STUDENT);

        if(students.size() != studentsIds.size()){
            throw new ResourceNotFoundException("One or more student IDs were not found or do not have the STUDENT role");
        }

        for(User student: students){
            if(!assignment.getStudents().contains(student)){
                assignment.getStudents().add(student);
            }
        }
        assignment.setStatus(Status.ASSIGNED);
        Assignment savedAssignment = assignmentRepository.save(assignment);
        log.info("{} student are added in assignment ID: {}", students.size(), assignment.getAssignmentId());
        return modelMapper.map(savedAssignment, AssignmentResponse.class);
    }
}
