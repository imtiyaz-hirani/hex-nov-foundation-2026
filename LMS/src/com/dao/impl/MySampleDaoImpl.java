package com.dao.impl;

import com.dao.MySampleDao;
import com.exception.InvalidInputException;
import com.exception.InvalidListException;

import java.util.List;

// this is our service class that writes logic
public class MySampleDaoImpl implements MySampleDao {

    @Override
    public int sum(int x, int y) {
        return x+y;
    }

    /*
     * Validations:
     * mark of each subject shd be between 0-100
     * there shd be min 3 subject marks and max 7 subjects
     *
     * if percent > 75 : A
     * if percent > 65 : B
     * otherwise: C
     * */
    @Override
    public String computeGrade(List<Double> list) {
        /* validation */
        if(list == null || list.isEmpty()){
            throw new InvalidListException("List cannot be null or empty");
        }

        if(list.size() <3 || list.size() > 7){
            throw new InvalidInputException("There shd be min 3 subject and max 7 subjects");
        }

        list.forEach(e-> {
            if(e>100 || e<0){
                throw new InvalidInputException("Marks of each subject shd be between 0-100");

            }
        }) ;

        /* functional logic */
        // compute no. of subjects
        int numSubjects = list.size();
        // compute total marks
        double totalMarks = list.size() * 100;
        // compute marks scored
        double marksScored =  list.stream().mapToDouble(e -> e).sum();
        // compute percent
        double percent  = (marksScored * 100) / totalMarks;
        // compute grade
        return  percent >= 75? "A" : percent > 65? "B" : "C";
    }
}
