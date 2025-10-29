package com.javacourse.collection_framework;

import java.lang.reflect.Array;
import java.util.Arrays;

public class PatternMatching {
    public static void main(String[] args) {
        String[] strs = {"files", "flyover", "flower"};

        String res = Arrays.stream(strs)
                .filter(s -> s.contains("fly"))
                .findAny().orElseGet(() -> "");
        boolean inMatched = Arrays.stream(strs)
                        .anyMatch(s -> s.contains("flied"));
        System.out.println(res);
        System.out.println(inMatched);
    }
}
