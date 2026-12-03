package com.oops.service;

import com.oops.enums.Plan;

public class LearnerService {

    public double monthlyFees(Plan plan){
        // switch case of java 25
        return switch(plan){
            case FREE -> 0;
            case BASIC -> 499;
            case PREMIUM -> 999;
        };
    }

    public String courseAccess(Plan plan){
        //switch case of java 21
        switch(plan){
            case FREE :
                return "Access to intro videos";
            case BASIC:
                return "Access to all courses";
            case PREMIUM:
                return "Access to all courses + live sessions";
            default:
                return "Invalid plan";
        }

    }
}
