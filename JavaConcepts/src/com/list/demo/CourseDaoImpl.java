package com.list.demo;

import com.utility.CourseUtility;

import java.util.List;

public class CourseDaoImpl implements CourseDao{
    @Override
    public void displayAllCourses(List<Course> list) {
        list.forEach(System.out :: println); //this will display elements inside list one by one
    }

    @Override
    public List<Course> sortCoursesByFee(List<Course> list, SortDirection sortDirection) {
        list.sort(new CourseUtility(sortDirection));
        return list;
    }
}
