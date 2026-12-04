package com.list.demo;

import com.utility.IdUtility;

import java.util.Arrays;
import java.util.List;

public class CourseRepository {

    List<Course> getAllCourses(){
        Course c1 = new Course(IdUtility.getIdV2(), "SQL Pro", 3200, null);
        Course c2 = new Course(IdUtility.getIdV2(), "Java Pro", 4300, null);
        Course c3 = new Course(IdUtility.getIdV2(), "Spring Pro", 6700, null);
        Course c4 = new Course(IdUtility.getIdV2(), "React Pro", 3100, null);

        return Arrays.asList(c1,c2,c3,c4);
    }
}
