package com.erp.eccs.services.UserService;

import com.erp.eccs.entities.Roles;
import com.erp.eccs.repositories.StaffRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    StaffService staffService;



    @Autowired
    StaffRepo staffRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Fetch user from database (mocked here)
        return staffRepo.findByStaffId(username)
                .map(staff -> User.withUsername(staff.getStaffId())
                        .password(staff.getPassword()) // Password is already hashed
                        .roles(staff.getRoles().stream()
                                .map(Roles::getRoleName)
                                .toArray(String[]::new))
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }
}
