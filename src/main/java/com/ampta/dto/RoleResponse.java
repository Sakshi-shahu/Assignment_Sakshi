package com.ampta.dto;

import com.ampta.entity.RoleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleResponse {
    private Long roleId;
    private RoleType name;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
