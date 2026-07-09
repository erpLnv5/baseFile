package com.erp.eccs.services.UserService;

import com.erp.eccs.entities.Staff;

public interface StaffService {
    public Staff loadStaffByStaffId(String staffId);

    public Staff registerStaff(Staff user);


}
