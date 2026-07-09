package com.erp.eccs.services.PermissionService;

import com.erp.eccs.entities.Permissions;
import com.erp.eccs.repositories.PermissionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {
    @Autowired
    private PermissionRepo permissionRepo;
    @Override
    public Permissions savePermissions(Permissions permissions) {
        return permissionRepo.save(permissions);
    }

    @Override
    public Permissions getById(long id) {
        return permissionRepo.findById(id).get();
    }

    @Override
    public List<Permissions> getAllPermissions() {
        return permissionRepo.findAll();
    }
}
