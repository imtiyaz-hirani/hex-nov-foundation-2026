package com.map.demo;

import java.util.List;
import java.util.Map;

public interface CourseDao {

    Map<Long, List<Course>> prepareMap(List<Instructor> iList, List<Course> cList);
    List<Course> getCoursesByInstructor(List<Course> cList, long instructorId);
}
