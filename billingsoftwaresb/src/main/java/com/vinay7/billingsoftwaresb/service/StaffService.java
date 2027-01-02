package com.vinay7.billingsoftwaresb.service;

import com.vinay7.billingsoftwaresb.io.StaffRequest;
import com.vinay7.billingsoftwaresb.io.StaffResponse;

import java.util.List;

public interface StaffService {
    StaffResponse createStaff(StaffRequest request);

    String getStaffRole(String email);

    List<StaffResponse> readStaff();

    void deleteStaff(String id);

}
