package com.learnJava.functionalInterface;

import com.learnJava.data.Student;
import com.learnJava.data.StudentDataBase;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class FunctionStudentExample {

    static Function<List<Student>, Map<String, Double>> studentFunction = (students -> {;
        Map<String, Double> stringGradeMap = new HashMap<>();
        students.forEach((student -> {
            if (PredicateStudentExample.p1.test(student)) {
                stringGradeMap.put(student.getName(), student.getGpa());
            }
        }));
        return stringGradeMap;
    });

    public static void main(String[] args) {
        System.out.println(studentFunction.apply(StudentDataBase.getAllStudents()));
    }
}
