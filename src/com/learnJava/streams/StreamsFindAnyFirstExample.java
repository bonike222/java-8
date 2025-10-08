package com.learnJava.streams;

import com.learnJava.data.Student;
import com.learnJava.data.StudentDataBase;

import java.util.Optional;

public class StreamsFindAnyFirstExample {

    public static Optional<Student> findAnyStudent() {

        return StudentDataBase.getAllStudents().stream()
                .filter(student -> student.getGpa() >= 3.9)
                .findAny();

    }

    public static Optional<Student> findFirstStudent() {

        return StudentDataBase.getAllStudents().stream()
                .filter(student -> student.getGpa() >= 3.9)
                .findFirst();

    }

    public static void main(String[] args) {
        Optional<Student> studentOptional = findAnyStudent();
        if (studentOptional.isPresent()) {
            System.out.println(studentOptional.get());
        } else {
            System.out.println("No student found");
        }

        Optional<Student> studentOptionalFindFirst = findFirstStudent();
        if (studentOptionalFindFirst.isPresent()) {
            System.out.println(studentOptionalFindFirst.get());
        } else {
            System.out.println("No student found");
        }
    }
}
