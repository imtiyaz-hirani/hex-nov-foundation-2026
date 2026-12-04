package com.list.demo;

import java.util.List;

public interface CourseDao {
    void displayAllCourses(List<Course> list);
    List<Course> sortCoursesByFee(List<Course> list, SortDirection sortDirection);
}
