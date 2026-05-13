package org.example.Collections;/*
Given:
List<String> cars = List.of("kia", "kona", "audi", "abc");
Expected Output: Map<Character, List<String>>
k: kia, kona
a: audi, abc
Requirement:
Do this using Java 8.*/

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

class MapsPractice {

    public static void main(String[] args) {
        List<String> cars = List.of("kia", "kona", "audi", "abc");
        LinkedHashMap<Character, List<String>> mp = new LinkedHashMap<>();
        for (String str : cars) {
            char frstChar = str.charAt(0);
            if (mp.containsKey(frstChar)) {
                mp.get(frstChar).add(str);
            } else {
                ArrayList<String> objects = new ArrayList<>();
                objects.add(str);
                mp.put(frstChar, objects);
            }
        }

        System.out.println(mp);
    }

}



