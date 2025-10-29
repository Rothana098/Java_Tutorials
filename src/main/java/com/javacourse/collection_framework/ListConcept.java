package com.javacourse.collection_framework;

import java.util.*;

public class ListConcept {
    public static void main(String[] args) {
        // ArrayList -> backed by dynamic array
        // Mutable List
        List<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        System.out.println(nums);
        // Immutable List
        List<Integer> num2 = List.of(1, 2, 3, 4, 5);
        System.out.println(num2);
        System.out.println(nums.size());
        System.out.println(nums.get(1));
        nums.set(1, 10);
        System.out.println(nums);
        System.out.println(nums.contains(3));
        System.out.println(num2.contains(5));
//        num2.set(1, 10);
//        System.out.println(num2); error
        // Link List -> doubly linked list
        List<Integer> myList = new LinkedList<>();
        myList.add(1);
        myList.add(2);
        myList.add(3);
        System.out.println(myList);
//        myList.set(1, 10);
        myList.add(1, 10);
        System.out.println(myList);
        // sort - 1st way
        Collections.sort(myList);
        System.out.println(myList);
//        Collections.sort(myList, Comparator.reverseOrder());
//        System.out.println(myList);
        myList.sort(Collections.reverseOrder());
        System.out.println(myList);
        System.out.println(Collections.EMPTY_LIST);
        System.out.println(List.of());
    }
}