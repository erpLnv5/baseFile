package com.erp.eccs.services.RoleService;

import com.erp.eccs.entities.Roles;
import com.erp.eccs.repositories.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService{

    @Autowired
    RoleRepo roleRepo;

    @Override
    public Roles saveRole(Roles role) {
        return roleRepo.save(role);
    }

    @Override
    public Roles getRoleById(long id) {
        return roleRepo.findById(id).get();
    }

    @Override
    public List<Roles> getAllRoles() {
        return roleRepo.findAll();
    }


}
