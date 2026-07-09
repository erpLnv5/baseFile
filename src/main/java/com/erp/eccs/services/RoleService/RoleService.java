package com.erp.eccs.services.RoleService;


import com.erp.eccs.entities.Roles;

import java.util.List;

public interface RoleService {
    Roles saveRole(Roles role);

    Roles getRoleById(long id);

    List<Roles> getAllRoles();

}
