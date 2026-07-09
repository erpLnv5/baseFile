package com.erp.eccs.controllers;

import com.erp.eccs.entities.Permissions;

import com.erp.eccs.services.PermissionService.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/permissions")
public class PermissionController {
    @Autowired
    PermissionService permissionService;

    @PostMapping("/")
    public ResponseEntity<Permissions> create(@RequestBody Permissions permissions){

        return new ResponseEntity<>(permissionService.savePermissions(permissions), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Permissions> getPermissionById(@PathVariable("id") long id){

        return new ResponseEntity<>(permissionService.getById(id), HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<Permissions>> getAllPermissions(){

        return new ResponseEntity<>(permissionService.getAllPermissions(), HttpStatus.OK);
    }

}
