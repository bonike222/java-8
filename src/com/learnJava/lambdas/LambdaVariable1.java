package com.learnJava.lambdas;

import java.util.function.Consumer;

public class LambdaVariable1 {

    static int value = 4;

    public static void main(String[] args) {

        Consumer<Integer> c1 = (i) -> {
            value++;
            // value++; // not allowed as value is not effectively final
            System.out.println(i + value);
        };

        c1.accept(4);
    }
}
