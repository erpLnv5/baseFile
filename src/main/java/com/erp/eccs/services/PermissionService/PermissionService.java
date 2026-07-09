package com.erp.eccs.services.PermissionService;

import com.erp.eccs.entities.Permissions;

import java.util.List;

public interface PermissionService {
    Permissions savePermissions(Permissions permissions);

    Permissions getById(long id);

    List<Permissions> getAllPermissions();
}
