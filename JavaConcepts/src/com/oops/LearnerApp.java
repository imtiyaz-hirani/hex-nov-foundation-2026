package com.oops;

import com.oops.entity.Learner;
import com.oops.enums.Plan;
import com.oops.service.LearnerService;

public class LearnerApp {

    void main(){
        Learner l1 = new Learner(1,"harry", Plan.BASIC);
        Learner l2 = new Learner(4,"ronald", Plan.FREE);
        Learner l3 = new Learner(3,"hermione", Plan.PREMIUM);
        Learner l4 = new Learner(2,"gini", Plan.BASIC);
        Learner l5 = new Learner(5,"draco", Plan.PREMIUM);

        Learner[] arry = new Learner[]{l1,l2,l3,l4,l5};

        LearnerService learnerService = new LearnerService();

        for(Learner l : arry){
            IO.println(l.getId());
            IO.println(l.getName());
            IO.println("Plan: " +l.getPlan());
            IO.println("Monthly Fee: INR. " + learnerService.monthlyFees(l.getPlan()));
            IO.println("Course Access: " + learnerService.courseAccess(l.getPlan()));
            IO.println("-------------------------------------------------");
        }
    }
}
