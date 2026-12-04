package com.list.demo;

import java.util.List;

public class Main {
    void main(){
        CourseRepository courseRepository = new CourseRepository();
        CourseDao courseDao = new CourseDaoImpl(); //polymorphic
        IO.println("--------------All Courses-----------------");
        courseDao.displayAllCourses(courseRepository.getAllCourses());
        IO.println("-----------Sorted Courses by FEE ASC--------");
        List<Course> listSortedAsc = courseDao.sortCoursesByFee(courseRepository.getAllCourses(), SortDirection.ASC);
        courseDao.displayAllCourses(listSortedAsc);
        IO.println("-----------Sorted Courses by FEE DESC--------");
        List<Course> listSortedDesc = courseDao.sortCoursesByFee(courseRepository.getAllCourses(),SortDirection.DESC);
        courseDao.displayAllCourses(listSortedDesc);
        IO.println("-----------------------------------------------");
    }
}
