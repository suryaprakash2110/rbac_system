package com.rbac.service;

import com.rbac.entity.Permission;
import com.rbac.exception.ResourceNotFoundException;
import com.rbac.repository.PermissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PermissionService {
    
    @Autowired
    private PermissionRepository permissionRepository;
    
    public Permission createPermission(String name, String description) {
        if (permissionRepository.existsByName(name)) {
            throw new RuntimeException("Permission already exists: " + name);
        }
        
        Permission permission = new Permission();
        permission.setName(name);
        permission.setDescription(description);
        return permissionRepository.save(permission);
    }
    
    public Permission getPermissionById(Long id) {
        return permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permission not found with id: " + id));
    }
    
    public List<Permission> getAllPermissions() {
        return permissionRepository.findAll();
    }
    
    public void deletePermission(Long id) {
        Permission permission = getPermissionById(id);
        permissionRepository.delete(permission);
    }
}