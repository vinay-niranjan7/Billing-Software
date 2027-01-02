package com.vinay7.billingsoftwaresb.repository;

import com.vinay7.billingsoftwaresb.entity.StaffEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StaffRepository extends JpaRepository<StaffEntity,Long> {

    Optional<StaffEntity> findByEmail(String email);

    Optional<StaffEntity> findByStaffId(String staffId);
}
