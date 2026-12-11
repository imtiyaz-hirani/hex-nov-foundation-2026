package com.dao.test;

import com.dao.MySampleDao;
import com.dao.impl.MySampleDaoImpl;
import com.exception.InvalidInputException;
import com.exception.InvalidListException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class MySampleDaoTest {
    MySampleDao dao = new MySampleDaoImpl();

    // test methods are always void
    @Test
    public void sum(){
        // use case 1 : both positive
        Assertions.assertEquals(9, dao.sum(4,5));
        // UC 2: +ve + -ve
        Assertions.assertEquals(-1, dao.sum(4,-5));
        // UC 3: -ve + -ve
        Assertions.assertEquals(-9, dao.sum(-4,-5));
    }

    @Test
    public void computeGrade(){
        // UC 1: list is null and empty
        Assertions.assertEquals("List cannot be null or empty" ,
                Assertions.assertThrows(InvalidListException.class,
                                ()-> dao.computeGrade(null))
                .getMessage());

        Assertions.assertEquals("List cannot be null or empty" ,
                Assertions.assertThrows(InvalidListException.class,
                                ()-> dao.computeGrade(List.of()))
                        .getMessage());

        // UC 2: list has more than 7 subjects or less than 3 subjects
        List<Double> list1 = List.of(75d,86d);
        List<Double> list2 = List.of(75d,86d,54D,65D,34D,90D,54D,67D,54D);

        Assertions.assertEquals("There shd be min 3 subject and max 7 subjects" ,
                Assertions.assertThrows(InvalidInputException.class,
                                ()-> dao.computeGrade(list2))
                        .getMessage());

        Assertions.assertEquals("There shd be min 3 subject and max 7 subjects" ,
                Assertions.assertThrows(InvalidInputException.class,
                                ()-> dao.computeGrade(list1))
                        .getMessage());

        // UC 3: some subject marks are less than 0 or more than 100
        List<Double> list3 = List.of(75d,86d, -45d);
        List<Double> list4 = List.of(75d,86d,54D,65D, 101d);

        Assertions.assertEquals("Marks of each subject shd be between 0-100" ,
                Assertions.assertThrows(InvalidInputException.class,
                                ()-> dao.computeGrade(list3))
                        .getMessage());

        Assertions.assertEquals("Marks of each subject shd be between 0-100" ,
                Assertions.assertThrows(InvalidInputException.class,
                                ()-> dao.computeGrade(list4))
                        .getMessage());
        // UC 4: Correct input, 4 subjects given, check for grade (A)
        List<Double> list5 = List.of(75d,86d,84D,65D );
        Assertions.assertEquals("A", dao.computeGrade(list5));

        // UC 5: Correct input, 4 subjects given, check for grade (B)
        List<Double> list6 = List.of(75d,86d,54D,65D );
        Assertions.assertEquals("B", dao.computeGrade(list6));

        // UC 6: Correct input, 4 subjects given, check for grade (C)
        List<Double> list7 = List.of(55d,56d,54D,65D );
        Assertions.assertEquals("C", dao.computeGrade(list7));

    }
}
