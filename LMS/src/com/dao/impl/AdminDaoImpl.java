package com.dao.impl;

import com.dao.AdminDao;
import com.dto.CourseDto;
import com.dto.LearnerDto;
import com.repository.AdminRepository;

import java.util.List;

public class AdminDaoImpl implements AdminDao {
    AdminRepository adminRepository = new AdminRepository();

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

        return null;
    }
}
