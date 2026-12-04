package com.oops.dao;

import com.oops.entity.Learner;

import java.util.List;

public interface LearnerDaoV2 {
    Learner getLearnerDetailsByUsername(String username);
    List<?> allCoursesEnrolledByLearner(long learnerId);

    public default long countCoursesEnrolled(long learnerId){
        IO.println("countCoursesEnrolled logic goes here..");
        return 2;
    }
}
