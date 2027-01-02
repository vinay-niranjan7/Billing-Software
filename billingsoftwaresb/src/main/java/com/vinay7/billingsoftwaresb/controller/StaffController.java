package com.vinay7.billingsoftwaresb.controller;


import com.vinay7.billingsoftwaresb.io.StaffRequest;
import com.vinay7.billingsoftwaresb.io.StaffResponse;
import com.vinay7.billingsoftwaresb.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class StaffController {

    private final StaffService staffService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public StaffResponse registerStaff(@RequestBody StaffRequest request){
        try{
           return staffService.createStaff(request);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unable to create staff"+e.getMessage());
        }
    }

    @GetMapping("/staff")
    public List<StaffResponse> readStaff(){
        return staffService.readStaff();
    }

    @DeleteMapping("/staff/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStaff(@PathVariable String id){
        try{
            staffService.deleteStaff(id);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Staff not found");
        }
    }
}
