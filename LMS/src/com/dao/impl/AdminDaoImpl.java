package com.dao.impl;

import com.dao.AdminDao;
import com.dto.CourseDto;
import com.dto.LearnerDto;
import com.repository.AdminRepository;

import java.util.List;
import java.util.Scanner;

public class AdminDaoImpl implements AdminDao {
    AdminRepository adminRepository = new AdminRepository();
    Scanner sc = new Scanner(System.in);
    @Override
    public List<CourseDto> getCourseInfo() {
        return adminRepository.getCourseInfo();
    }

    @Override
    public List<LearnerDto> getLearnerInfo() {
        return  adminRepository.getLearnerInfo();
    }

    @Override
    public List<CourseDto> getCourseInfoByDepartment() {
        List<CourseDto> list = adminRepository.getCourseInfo(); // this comes from DB
        // I want to show only department names from this list using stream's map op

        List<String> listDept =
                list.stream()    // convert List to stream
                        .map(c-> c.departmentName())  // reduce list to only department names
                        .distinct()  // ignore duplicates
                        .toList(); // re-convert back to List

        int count = 1;
        for(String dept : listDept){
            IO.println("Press " + count++ + " for " + dept);
        }
        int input = sc.nextInt();
        if(input < 1 || input > listDept.size()){
            IO.println("Invalid dept..");
            return List.of();
        }
        List<CourseDto> filteredList =
        list.stream()  // Only those elements that satisfy the condition stay in the list.
                .filter(dto -> dto.departmentName().equals(listDept.get(input-1)))
                .toList();

        return filteredList;
    }
}
