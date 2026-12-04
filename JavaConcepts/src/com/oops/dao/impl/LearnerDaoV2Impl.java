package com.oops.dao.impl;

import com.oops.dao.LearnerDaoV2;
import com.oops.entity.Learner;

import java.util.List;

public class LearnerDaoV2Impl implements LearnerDaoV2 {
// If a class implements an interface, it needs to override all abstract methods of that interface
    @Override
    public Learner getLearnerDetailsByUsername(String username) {
        return null;
    }

    @Override
    public List<?> allCoursesEnrolledByLearner(long learnerId) {
        return List.of();
    }
}
