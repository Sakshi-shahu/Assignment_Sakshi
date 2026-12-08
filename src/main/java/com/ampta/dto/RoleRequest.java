package com.ampta.dto;

import com.ampta.entity.RoleType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleRequest {
    @NotNull(message = "Role name is required (SUPER_ADMIN, ADMIN, TRAINER, STUDENT)")
    private RoleType name;
    private String description;
}
