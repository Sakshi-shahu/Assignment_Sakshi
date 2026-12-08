package com.ampta.dto;

import com.ampta.entity.Status;
import com.ampta.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssignmentResponse {
    private String assignmentId;
    private String title;
    private String description;
    private LocalDateTime assignedDate;
    private LocalDateTime dueDate;
    private double maxMarks;
    private Status status;
    private List<User> students = new ArrayList<>();

}
