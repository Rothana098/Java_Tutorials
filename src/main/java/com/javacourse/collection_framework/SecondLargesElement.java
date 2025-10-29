package com.javacourse.collection_framework;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SecondLargesElement {
    public static void main(String[] args) {
        int [] a = {1, 4, 2, 3, 6, 7, 5, 8};
        int n = a.length;

        int i = Arrays.stream(a)
                .sorted()
                .skip(n - 2)
                .findFirst().orElseGet(() -> -1);

        System.out.println(i);
    }
}
