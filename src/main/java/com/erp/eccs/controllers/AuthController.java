package com.erp.eccs.controllers;

import com.erp.eccs.dtos.AuthRequestDto;
import com.erp.eccs.dtos.AuthResponseDto;
import com.erp.eccs.entities.Permissions;
import com.erp.eccs.entities.Roles;
import com.erp.eccs.entities.Staff;
import com.erp.eccs.security.JwtRequest;

import com.erp.eccs.services.JwtService.JwtUtil;
import com.erp.eccs.services.UserService.CustomUserDetailsService;
import com.erp.eccs.services.UserService.StaffService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.Set;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private StaffService staffService;

    @Autowired
    private CustomUserDetailsService userDetailsService;
    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/login")
    public ResponseEntity<?> createJwtToken(@RequestBody AuthRequestDto jwtRequest) {


        String staffId = jwtRequest.getStaffId();

        Staff staff = staffService.loadStaffByStaffId(staffId);
        long id = staff.getId();

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(staffId, jwtRequest.getPassword())
        );
        System.out.println("Principal - "+authentication);

        if (authentication.isAuthenticated()) {
            // Generate JWT token
            String token = jwtUtil.generateToken(staffId, staff.getRoles());
            String tokenExpiry = jwtUtil.getTokenExpiry(token).toString(); // Assume this method exists in JwtUtil

            // Get roles
            Set<String> roles = staff.getRoles().stream()
                    .map(Roles::getRoleName)
                    .collect(Collectors.toSet());

            // Get permissions from roles
            Set<String> permissions = staff.getRoles().stream()
                    .flatMap(role -> role.getPermissions().stream())
                    .map(Permissions::getPermissionName)
                    .collect(Collectors.toSet());

            // Create response object
            AuthResponseDto response = new AuthResponseDto(id,staffId, roles, permissions, token, tokenExpiry);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            throw new UsernameNotFoundException("Invalid user request!");
        }

    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Staff staff) {
        return new ResponseEntity<>(staffService.registerStaff(staff), HttpStatus.OK);
    }

    @GetMapping("/test")
    public ResponseEntity<?> test() {
        return new ResponseEntity<>("This is Test API. This Api can be accessed without Authentication", HttpStatus.OK);
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response) {
        // Remove JWT from cookies
        Cookie cookie = new Cookie("Authorization", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(true); // Set true if using HTTPS
        cookie.setPath("/");
        cookie.setMaxAge(0); // Expire immediately

        response.addCookie(cookie);

        return "Logged out successfully!";
    }
}
