package com.learnJava.streams;

import com.learnJava.data.Student;
import com.learnJava.data.StudentDataBase;

import java.util.List;
import java.util.Set;

import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toSet;

public class StreamsMapExample {

    public static List<String> namesList() {
        List<String> studentList = StudentDataBase.getAllStudents().stream()
                // Student as an input -> Student Name
                .map(Student::getName)
                .map(String::toUpperCase)
                .collect(toList());

        return studentList;
    }

    public static Set<String> namesSet() {
        Set<String> studentSet = StudentDataBase.getAllStudents().stream()
                // Student as an input -> Student Name
                .map(Student::getName)
                .map(String::toUpperCase)
                .collect(toSet());

        return studentSet;
    }

    public static void main(String[] args) {

        System.out.println(namesList());
        System.out.println(namesSet());
    }
}
