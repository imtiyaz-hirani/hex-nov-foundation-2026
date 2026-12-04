package com.map.demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CourseDaoImpl implements CourseDao{

    @Override
    public Map<Long, List<Course>> prepareMap(List<Instructor> iList, List<Course> cList) {
        Map<Long, List<Course>> map = new HashMap<>();
        for(Instructor i :iList){ // i=i1 i=i2 i=i3 i=i4
            // figure out the courses that belong to instrutor i.
            map.put(i.getId() , getCoursesByInstructor(cList,i.getId() ));
        }

        return map;
    }

    @Override
    public List<Course> getCoursesByInstructor(List<Course> cList, long instructorId) {
        List<Course> filteredList = new ArrayList<>();
        for(Course c : cList){
            if(c.getInstructor().getId() == instructorId)
                filteredList.add(c);
        }
        return filteredList;
    }
}
