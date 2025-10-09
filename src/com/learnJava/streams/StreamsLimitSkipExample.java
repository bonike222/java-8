package com.learnJava.streams;

import java.util.List;
import java.util.Optional;

public class StreamsLimitSkipExample {

    public static Optional<Integer> limit(List<Integer> integers) {
        return integers.stream()
                .limit(3)   //6,7,8
                .reduce((x,y) -> x + y);
    }

    public static Optional<Integer> skip(List<Integer> integers) {
        return integers.stream()
                .skip(3)    //9,10
                .reduce((x,y) -> x + y);
    }

    public static void main(String[] args) {

        List<Integer> numbers = List.of(6,7,8,9,10);
        Optional<Integer> limitResult = limit(numbers);
        if (limitResult.isPresent()) {
            System.out.println("Limit Result : " + limitResult.get());
        } else {
            System.out.println("No input is passed");
        }

        Optional<Integer> skipResult = skip(numbers);
        if (skipResult.isPresent()) {
            System.out.println("Skip Result : " + skipResult.get());
        } else {
            System.out.println("No input is passed");
        }
    }
}
