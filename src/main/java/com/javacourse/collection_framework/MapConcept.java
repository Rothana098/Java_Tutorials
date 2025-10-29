package com.javacourse.collection_framework;

import java.util.*;

public class MapConcept {
    public static void main(String[] args) {
//        Map<Integer, Integer> map = new HashMap<>();
        var map = new HashMap<Integer, Integer>();
        map.put(2, 4);
        map.put(4, 8);
        map.put(10, 20);
        map.put(1, 2);
        System.out.println(map);

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println();

        map.forEach((key, value) -> System.out.println(key + " -> " + value));

        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue(21));

        map.putIfAbsent(2, 8);
        System.out.println(map);

        map.computeIfPresent(2, (key, value) -> value < key ? key * 3 : value * 2);
        System.out.println(map);

//        Map<Integer, Integer> linkedMap = new LinkedHashMap<>();
        var linkedMap = new LinkedHashMap<Integer, Integer>();
        linkedMap.put(2, 6);
        linkedMap.put(6, 18);
        linkedMap.put(1, 3);

        System.out.println(linkedMap);

//        NavigableMap<Integer, Integer> navigableMap = new TreeMap<>(Comparator.reverseOrder());
        var navigableMap = new TreeMap<Integer, Integer>(Comparator.reverseOrder());
        navigableMap.put(20, 30);
        navigableMap.put(10, 20);
        navigableMap.put(50, 60);

        System.out.println(navigableMap);

        System.out.println(navigableMap.descendingMap());

        System.out.println(navigableMap.firstEntry() + " : " + navigableMap.lastEntry());
        System.out.println(navigableMap.firstKey() + " : " + navigableMap.lastKey());

        System.out.println(map.keySet() + " :: " + map.values());
    }
}
