package com.ampta.service.impl;

import com.ampta.dto.UserRequest;
import com.ampta.dto.UserResponse;
import com.ampta.entity.Role;
import com.ampta.entity.RoleType;
import com.ampta.entity.User;
import com.ampta.exception.ForbiddenException;
import com.ampta.exception.ResourceAlreadyExistsException;
import com.ampta.exception.ResourceNotFoundException;
import com.ampta.repository.RoleRepository;
import com.ampta.repository.UserRepository;
import com.ampta.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;


    @Override
    public UserResponse createAdmin(UserRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new ResourceAlreadyExistsException("Email already exists: " + request.getEmail());
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + request.getRoleId()));

        if(!role.getName().equals(RoleType.ADMIN)){
            throw new ForbiddenException("Selected wrong role type: " + role.getName());
        }

        User user = modelMapper.map(request, User.class);
        user.setRole(role);

        User savedUser = userRepository.save(user);
        log.info("Created admin: {} with ID: {}", savedUser.getName(), savedUser.getUserId());

        return modelMapper.map(savedUser, UserResponse.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllAdmins() {
        return userRepository.findByRole_Name(RoleType.ADMIN)
                .stream()
                .map(user -> modelMapper.map(user, UserResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getAdminById(String adminId) {
        User user = userRepository.findByUserIdAndRole_Name(adminId, RoleType.ADMIN)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with ID: " + adminId));

        return modelMapper.map(user, UserResponse.class);
    }

    @Override
    public UserResponse updateAdmin(String adminId, UserRequest request) {
        User existingAdmin = userRepository.findByUserIdAndRole_Name(adminId, RoleType.ADMIN)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with ID: " + adminId));


        if(!existingAdmin.getEmail().equalsIgnoreCase(request.getEmail()) && userRepository.existsByEmail(request.getEmail())){
            throw new ResourceAlreadyExistsException("Email already exists: " + request.getEmail());
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID:" + request.getRoleId()));


        if(!role.getName().equals(RoleType.ADMIN)){
            throw new ForbiddenException("Selected wrong role type: " + role.getName());
        }

        existingAdmin.setEmail(request.getEmail());
        existingAdmin.setName(request.getName());
        existingAdmin.setPhone(request.getPhone());
        existingAdmin.setRole(role);
        existingAdmin.setActive(request.isActive());

        User updatedAdmin = userRepository.save(existingAdmin);
        log.info("Updated admin ID: {}", updatedAdmin.getUserId());
        return modelMapper.map(updatedAdmin, UserResponse.class);
    }

    @Override
    public void deleteAdminById(String adminId) {
        User user = userRepository.findByUserIdAndRole_Name(adminId, RoleType.ADMIN)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with ID: " + adminId));
        userRepository.delete(user);
        log.info("Deleted admin ID: {}", adminId);
    }

    @Override
    public void changeAdminActiveStatus(String adminId, boolean status) {
        userRepository.findByUserIdAndRole_Name(adminId, RoleType.ADMIN)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with ID: " + adminId));
        userRepository.updateActiveStatus(adminId, status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllTrainers() {
        return userRepository.findByRole_Name(RoleType.TRAINER)
                .stream()
                .map(user -> modelMapper.map(user, UserResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllStudents() {
        return userRepository.findByRole_Name(RoleType.STUDENT)
                .stream()
                .map(user -> modelMapper.map(user, UserResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user, UserResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse createTrainer(UserRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new ResourceAlreadyExistsException("Email already exists: " + request.getEmail());
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + request.getRoleId()));

        if(!role.getName().equals(RoleType.TRAINER)){
            throw new ForbiddenException("Select wrong role type: " + role.getName());
        }

        User user = modelMapper.map(request, User.class);
        user.setRole(role);

        User savedUser = userRepository.saveAndFlush(user);
        log.info("Created trainer: {} with ID: {}", savedUser.getName(), savedUser.getUserId());

        return modelMapper.map(savedUser, UserResponse.class);
    }

    @Override
    public UserResponse createStudent(UserRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new ResourceAlreadyExistsException("Email already exists: " + request.getEmail());
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + request.getRoleId()));

        if(!role.getName().equals(RoleType.STUDENT)){
            throw new ForbiddenException("Select wrong role type: " + role.getName());
        }

        User user = modelMapper.map(request, User.class);
        user.setRole(role);

        User savedUser = userRepository.saveAndFlush(user);
        log.info("Created student: {} with ID: {}", savedUser.getName(), savedUser.getUserId());

        return modelMapper.map(savedUser, UserResponse.class);
    }

    @Override
    public UserResponse updateTrainer(String trainerId, UserRequest request) {
        User existingTrainer = userRepository.findByUserIdAndRole_Name(trainerId, RoleType.TRAINER)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with ID: " + trainerId));


        if(!existingTrainer.getEmail().equalsIgnoreCase(request.getEmail()) && userRepository.existsByEmail(request.getEmail())){
            throw new ResourceAlreadyExistsException("Email already exists: " + request.getEmail());
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID:" + request.getRoleId()));

        if(role.getName().equals(RoleType.ADMIN) || role.getName().equals(RoleType.SUPER_ADMIN)){
            throw new ForbiddenException("Selected wrong role type: " + role.getName());
        }

        existingTrainer.setEmail(request.getEmail());
        existingTrainer.setName(request.getName());
        existingTrainer.setPhone(request.getPhone());
        existingTrainer.setRole(role);
        existingTrainer.setActive(request.isActive());

        User updatedTrainer = userRepository.save(existingTrainer);
        log.info("Updated trainer ID: {}", updatedTrainer.getUserId());
        return modelMapper.map(updatedTrainer, UserResponse.class);
    }

    @Override
    public UserResponse updateStudent(String studentId, UserRequest request) {
        User existingStudent = userRepository.findByUserIdAndRole_Name(studentId, RoleType.STUDENT)
                .orElseThrow(() -> new ResourceNotFoundException("Admin not found with ID: " + studentId));


        if(!existingStudent.getEmail().equalsIgnoreCase(request.getEmail()) && userRepository.existsByEmail(request.getEmail())){
            throw new ResourceAlreadyExistsException("Email already exists: " + request.getEmail());
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID:" + request.getRoleId()));


        if(role.getName().equals(RoleType.ADMIN) || role.getName().equals(RoleType.SUPER_ADMIN)){
            throw new ForbiddenException("Selected wrong role type: " + role.getName());
        }

        existingStudent.setEmail(request.getEmail());
        existingStudent.setName(request.getName());
        existingStudent.setPhone(request.getPhone());
        existingStudent.setRole(role);
        existingStudent.setActive(request.isActive());

        User updatedStudent = userRepository.save(existingStudent);
        log.info("Updated student ID: {}", updatedStudent.getUserId());
        return modelMapper.map(updatedStudent, UserResponse.class);
    }

    @Override
    public void changeTrainerActiveStatus(String trainerId, boolean status) {
        userRepository.findByUserIdAndRole_Name(trainerId, RoleType.TRAINER)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with ID: " + trainerId));
        userRepository.updateActiveStatus(trainerId, status);
    }

    @Override
    public void changeStudentActiveStatus(String studentId, boolean status) {
        userRepository.findByUserIdAndRole_Name(studentId, RoleType.STUDENT)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));
        userRepository.updateActiveStatus(studentId, status);
    }

    @Override
    public UserResponse getTrainerById(String trainerId) {
        User user = userRepository.findByUserIdAndRole_Name(trainerId, RoleType.TRAINER)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with ID: " + trainerId));

        return modelMapper.map(user, UserResponse.class);
    }

    @Override
    public UserResponse getStudentById(String studentId) {
        User user = userRepository.findByUserIdAndRole_Name(studentId, RoleType.STUDENT)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        return modelMapper.map(user, UserResponse.class);
    }


}
