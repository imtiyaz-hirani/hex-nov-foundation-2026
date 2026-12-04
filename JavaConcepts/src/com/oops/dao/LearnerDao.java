package com.oops.dao;

import com.oops.entity.Learner;

import java.util.List;

public abstract class LearnerDao {
   public abstract Learner getLearnerDetailsByUsername(String username);
   public abstract List<?> allCoursesEnrolledByLearner(long learnerId);

   public long countCoursesEnrolled(long learnerId){
       IO.println("countCoursesEnrolled logic goes here..");
       return 2;
   }
}
/*
1. Y interface and not class
2. I am definng the tasks here, but what next?

Rules:
1. By default, the methods of interface are public
2. By default, the methods of interface are also abstract

If there is any abstract method in the class, we have to make the class as abstract.

? - wildcard operator - use when u don't know the type yet.
DEFINE   IMPLEMENT
* */