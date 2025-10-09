package com.learnJava.streams;

import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class StreamOfGenerateIterateExample {

    public static void main(String[] args) {
        // Stream.of
        System.out.println("Stream.of");
        Stream<String> stringStream = Stream.of("adam", "jim", "jenny");
        stringStream.forEach(System.out::println);

        // Stream.iterate
        System.out.println("Stream.iterate");
        Stream<Integer> iterateStream = Stream.iterate(1, x -> x * 2)
                .limit(10);
        iterateStream.forEach(System.out::println);

        // Stream.generate
        System.out.println("Stream.generate");
        Supplier<Integer> integerSupplier = new Random()::nextInt;
        Stream.generate(integerSupplier)
                .limit(5)
                .forEach(System.out::println);
    }
}
