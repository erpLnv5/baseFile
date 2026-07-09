package com.erp.eccs.repositories;

import com.erp.eccs.entities.Permissions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepo extends JpaRepository<Permissions,Long> {
}
