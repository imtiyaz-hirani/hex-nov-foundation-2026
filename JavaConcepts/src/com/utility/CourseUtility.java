package com.utility;

import com.list.demo.Course;
import com.list.demo.SortDirection;

import java.util.Comparator;

public class CourseUtility implements Comparator<Course> {

    private SortDirection sortDirection;

    public CourseUtility(SortDirection sortDirection) {
        this.sortDirection = sortDirection;
    }

    @Override
    public int compare(Course c1, Course c2) {
        switch(sortDirection){
            case ASC -> {
                if(c1.getFee() > c2.getFee())   //300 200  : swap(any positive)
                    return 1;
                if(c1.getFee() == c2.getFee()) //300 300 : do nothing(return zero)
                    return 0;
                if(c1.getFee() < c2.getFee()) //200 300 : do nothing(return -ve)
                    return -1;
            }
            case DESC -> {
                if(c1.getFee() < c2.getFee())   //300 200  : swap(any positive)
                    return 1;
                if(c1.getFee() == c2.getFee()) //300 300 : do nothing(return zero)
                    return 0;
                if(c1.getFee() > c2.getFee()) //200 300 : do nothing(return -ve)
                    return -1;
            }
        }


        return 0;
    }
}
