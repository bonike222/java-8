package com.learnJava.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamsMinMaxExample {

    public static int findMaxvalue(List<Integer> integerList) {
        return integerList.stream()
                .reduce(0, (x, y) -> x > y ? x : y);
    }

    public static Optional<Integer> findMinvalue(List<Integer> integerList) {
        return integerList.stream()
                .reduce( (x, y) -> x < y ? x : y);
    }

    public static Optional<Integer> findMaxvalueOptional(List<Integer> integerList) {
        return integerList.stream()
                .reduce( (x, y) -> x > y ? x : y);
    }

    public static void main(String[] args) {

//        List<Integer>  integerList = Arrays.asList(6,7,8,9,10);
        List<Integer>  integerList = new ArrayList<>();

        System.out.println("Max value is : " + findMaxvalue(integerList));

        Optional<Integer> minValueOptional = findMinvalue(integerList);
        System.out.println("minValueOptional : " + minValueOptional);

        if (minValueOptional.isPresent()) {
            System.out.println("MinValue using optional : " + minValueOptional.get());
        } else {
            System.out.println("Input list is empty");
        }

        Optional<Integer> maxValueOptional = findMaxvalueOptional(integerList);
        System.out.println("Optional Max value is : " + maxValueOptional);
        if(maxValueOptional.isPresent()){
            System.out.println("MaxValue using optional : " + maxValueOptional.get());
        } else {
            System.out.println("Input list is empty");
        }
    }

}
