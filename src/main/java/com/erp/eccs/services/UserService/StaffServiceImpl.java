package com.erp.eccs.services.UserService;

import com.erp.eccs.entities.Roles;
import com.erp.eccs.entities.Staff;
import com.erp.eccs.repositories.StaffRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class StaffServiceImpl implements StaffService {
    @Autowired
    private StaffRepo staffRepo;

    @Autowired
    PasswordEncoder passwordEncoder;
    @Override
    public Staff loadStaffByStaffId(String staffId) {
        return staffRepo.findByStaffId(staffId).get();
    }

    @Override
    public Staff registerStaff(Staff staff) {

        String staffId = staff.getStaffId();
        String staffName = staff.getStaffName();
        String password = staff.getPassword();
        String email = staff.getEmail();
        String pfNo = staff.getPfNo();

        String phoneNo = staff.getPhoneNo();

        String address = staff.getAddress();
        String gender = staff.getGender();
        String dateOfBirth = staff.getDateOfBirth();
        String dateOfJoining = staff.getDateOfJoining();
        Set<Roles> roles = staff.getRoles();
        // Check if username or email is already taken
        if (staffRepo.findByStaffId(staffId).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        // Create and save the user
        Staff newStaff = new Staff();

        newStaff.setStaffId(staffId);
        newStaff.setStaffName(staffName);
        newStaff.setPassword(passwordEncoder.encode(password)); // Encode password
        newStaff.setEmail(email);
        newStaff.setPfNo(pfNo);
        newStaff.setPhoneNo(phoneNo);
        newStaff.setAddress(address);
        newStaff.setGender(gender);
        newStaff.setDateOfBirth(dateOfBirth);
        newStaff.setDateOfJoining(dateOfJoining);
        newStaff.setRoles(roles);
        return staffRepo.save(newStaff);
    }
}
