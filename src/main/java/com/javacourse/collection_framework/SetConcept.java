package com.javacourse.collection_framework;

import java.util.*;

public class SetConcept {
    public static void main(String[] args) {
        // HashSet -> unordered set
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(3);
        set.add(10);
        set.add(5);
        System.out.println(set);
        System.out.println(set.contains(10));
        System.out.println(set.size());
        System.out.println(set.isEmpty());
        System.out.println(set.remove(5));
        System.out.println(set);
        for (int i : set) {
            System.out.println(i);
        }
//        set.forEach(e -> System.out.println(e));
        set.forEach(System.out::println);
        // LinkedHashSet -> ordered set
        Set<Integer> orderedSet = new LinkedHashSet<>();
        orderedSet.add(2);
        orderedSet.add(10);
        orderedSet.add(4);
        orderedSet.add(6);
        System.out.println(orderedSet);
        // TreeSet -> sorted set
        NavigableSet<Integer> sortedSet = new TreeSet<>(Comparator.reverseOrder());
        sortedSet.add(21);
        sortedSet.add(100);
        sortedSet.add(1);
        sortedSet.add(31);
        System.out.println("sortedSet -> " + sortedSet);
        System.out.println(sortedSet.headSet(31, true));
        System.out.println(sortedSet.tailSet(31, false));
        System.out.println(sortedSet.descendingSet());
        // Immutable Set
        Set<Integer> set1 = Set.of(2, 1, 4, 7, 5);
        System.out.println(set1);
    }
}
