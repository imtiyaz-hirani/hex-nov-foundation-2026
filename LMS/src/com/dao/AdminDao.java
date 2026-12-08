package com.dao;

import com.dto.CourseDto;

import java.util.List;

public interface AdminDao {
    List<CourseDto> getCourseInfo();
}
