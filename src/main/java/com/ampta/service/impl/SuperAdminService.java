package com.ampta.service.impl;

import com.ampta.dto.RoleRequest;
import com.ampta.dto.RoleResponse;
import com.ampta.dto.UserRequest;
import com.ampta.dto.UserResponse;
import com.ampta.service.RoleService;
import com.ampta.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SuperAdminService {

    private final UserService userService;
    private final RoleService roleService;

    public RoleResponse createRole(RoleRequest request){
        return roleService.createRole(request);
    }

    public List<RoleResponse> getAllRoles(){
        return roleService.getAllRoles();
    }

    public RoleResponse getRoleById(Long roleId){
        return roleService.getRoleById(roleId);
    }

    public UserResponse createAdmin(UserRequest request){
        return userService.createAdmin(request);
    }

    public List<UserResponse> getAllUsers(){
        return userService.getAllUsers();
    }

    public List<UserResponse> getAllAdmins(){
        return userService.getAllAdmins();
    }

    public List<UserResponse> getAllTrainers(){
        return userService.getAllTrainers();
    }

    public List<UserResponse> getAllStudents(){
        return userService.getAllStudents();
    }

    public UserResponse getAdminById(String adminId){
        return userService.getAdminById(adminId);
    }

    public UserResponse updateAdmin(String adminId, UserRequest request){
        return userService.updateAdmin(adminId, request);
    }

    public void deleteAdmin(String adminId){
        userService.deleteAdminById(adminId);
    }

    public void updateAdminActiveStatus(String adminId, boolean status){
        userService.changeAdminActiveStatus(adminId, status);
    }
}
