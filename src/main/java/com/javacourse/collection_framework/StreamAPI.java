package com.javacourse.collection_framework;

import java.util.List;
import java.util.Optional;

public class StreamAPI {
    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> evenNumbers = integers.stream().filter(e -> e % 2 == 0).toList();
        System.out.println(evenNumbers);

        // 1 -> 1 * 1, 2 -> 2 * 2
        Optional<Integer> optionalSum = integers.stream().map(e -> e * e).reduce(Integer::sum);
        System.out.println(optionalSum.orElseGet(() -> 0));

        int sum = 0;
        for(Integer i : integers) {
            int sq = i * i;
            sum += sq;
        }
        System.out.println(sum);
    }
}
