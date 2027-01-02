package com.vinay7.billingsoftwaresb.service.impl;

import com.vinay7.billingsoftwaresb.entity.StaffEntity;
import com.vinay7.billingsoftwaresb.io.StaffRequest;
import com.vinay7.billingsoftwaresb.io.StaffResponse;
import com.vinay7.billingsoftwaresb.repository.StaffRepository;
import com.vinay7.billingsoftwaresb.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StaffServiceImpl implements StaffService {

    private final StaffRepository staffRepository;
    private final PasswordEncoder passwordEncoder;
    @Override
    public StaffResponse createStaff(StaffRequest request) {
        StaffEntity newStaff = convertToEntity(request);
        newStaff = staffRepository.save(newStaff);
        return convertToResponse(newStaff);
    }

    private StaffResponse convertToResponse(StaffEntity newStaff) {
        return StaffResponse.builder()
                .name(newStaff.getName())
                .email(newStaff.getEmail())
                .staffId(newStaff.getStaffId())
                .createdAt(newStaff.getCreatedAt())
                .updatedAt(newStaff.getUpdatedAt())
                .role(newStaff.getRole())
                .build();
    }

    private StaffEntity convertToEntity(StaffRequest request) {
        return StaffEntity.builder()
                .staffId(UUID.randomUUID().toString())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole().toUpperCase())
                .name(request.getName())
                .build();
    }


    @Override
    public String getStaffRole(String email) {
        StaffEntity existingStaff = staffRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Staff not found for email: "+email));
        return existingStaff.getRole();
    }

    @Override
    public List<StaffResponse> readStaff() {
        return staffRepository.findAll()
                .stream()
                .map(staff -> convertToResponse(staff))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteStaff(String id) {
        StaffEntity existingStaff = staffRepository.findByStaffId(id)
                .orElseThrow(() -> new UsernameNotFoundException("Staff not found"));
        staffRepository.delete(existingStaff);
    }
}
