package com.erp.eccs.repositories;

import com.erp.eccs.entities.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepo extends JpaRepository<Roles, Long> {
}
