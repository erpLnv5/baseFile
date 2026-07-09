package com.erp.eccs.controllers;

import com.erp.eccs.entities.Staff;
import com.erp.eccs.services.UserService.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/staff")
public class StaffController {
    @Autowired
    StaffService staffService;

    @GetMapping("/{staffId}")
    public ResponseEntity<Staff> getStaff(@PathVariable String staffId) {
        return new ResponseEntity<>(staffService.loadStaffByStaffId(staffId), HttpStatus.OK);
    }
}
