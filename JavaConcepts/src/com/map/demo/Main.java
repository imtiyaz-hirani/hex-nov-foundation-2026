package com.map.demo;

import java.util.List;
import java.util.Map;

public class Main {

    void main(){
        // Fetch data from repository(store)
        CourseRepository courseRepository = new CourseRepository();
        List<Course> cList = courseRepository.getAllCourses();
        List<Instructor> iList =  courseRepository.getAllInstructors();

        CourseDao dao = new CourseDaoImpl();
        Map<Long, List<Course>> map =  dao.prepareMap(iList,cList);

        // Map iteration
        for(Long key : map.keySet()){
            IO.print(key);
            IO.print("-->");
            IO.println(map.get(key));
            IO.println("-------------------------");
        }
    }
}
