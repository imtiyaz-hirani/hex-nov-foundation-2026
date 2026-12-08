package com.dao.impl;

import com.dao.AdminDao;
import com.dto.CourseDto;
import com.repository.AdminRepository;

import java.util.List;

public class AdminDaoImpl implements AdminDao {
    AdminRepository adminRepository = new AdminRepository();

    @Override
    public List<CourseDto> getCourseInfo() {
        return adminRepository.getCourseInfo();
    }
}
