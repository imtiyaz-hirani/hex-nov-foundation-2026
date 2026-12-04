package com.map.demo;

import java.util.Arrays;
import java.util.List;

public class CourseRepository { // Data store

    Instructor i1 = new Instructor(1,"albus dumbledore", 250000);
    Instructor i2 = new Instructor(2,"severus snape", 180000);
    Instructor i3 = new Instructor(3,"jack reacher", 270000);
    Instructor i4 = new Instructor(4,"simon orielly", 230000);

    Course c1 = new Course(1, "SQL", 3500, i1);
    Course c2 = new Course(2, "JAVA", 6500, i1);
    Course c3 = new Course(3, "PYTHON", 5500, i2);
    Course c4 = new Course(4, "JS", 2500, i4);
    Course c5 = new Course(5, "REACT", 1500, i4);
    Course c6 = new Course(6, "SPRING BOOT", 9500, i4);

    public List<Course> getAllCourses(){
        return Arrays.asList(c1,c2,c3,c4,c5,c6);
    }

    public List<Instructor> getAllInstructors(){
        return Arrays.asList(i1,i2,i3,i4);
    }


}
