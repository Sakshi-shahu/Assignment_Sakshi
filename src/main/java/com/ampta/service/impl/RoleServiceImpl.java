package com.ampta.service.impl;

import com.ampta.dto.RoleRequest;
import com.ampta.dto.RoleResponse;
import com.ampta.entity.Role;
import com.ampta.exception.ResourceAlreadyExistsException;
import com.ampta.exception.ResourceNotFoundException;
import com.ampta.repository.RoleRepository;
import com.ampta.service.RoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;

    @Override
    public RoleResponse createRole(RoleRequest request) {
        if(roleRepository.existsByName(request.getName())){
            throw new ResourceAlreadyExistsException("Role already exists with name: " + request.getName());
        }

        Role role = modelMapper.map(request, Role.class);
        Role savedRole = roleRepository.save(role);

        log.info("Created Role: {} with ID: {}", savedRole.getName(), savedRole.getRoleId());
        return modelMapper.map(savedRole, RoleResponse.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponse> getAllRoles() {
        return roleRepository.findAll()
                .stream()
                .map(role -> modelMapper.map(role, RoleResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public RoleResponse getRoleById(Long roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with ID: " + roleId));

        return modelMapper.map(role, RoleResponse.class);
    }
}
