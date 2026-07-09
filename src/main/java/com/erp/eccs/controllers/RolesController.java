package com.erp.eccs.controllers;

import com.erp.eccs.entities.Roles;
import com.erp.eccs.services.RoleService.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RolesController {

    @Autowired
    RoleService roleService;

    @PostMapping("/")
    public ResponseEntity<Roles> create(@RequestBody Roles roles){

        return new ResponseEntity<>(roleService.saveRole(roles), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Roles> getById(@PathVariable("id") long id){
        return new ResponseEntity<>(roleService.getRoleById(id), HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<Roles>> getAll(){
        return new ResponseEntity<>(roleService.getAllRoles(), HttpStatus.OK);
    }
}
