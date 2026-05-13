package org.example.Comparator;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Grouping {

    public static void main(String[] args) {
        List<String> cars = List.of("kia", "kona", "audi", "abc");
        Map<Character, List<String>> mp = new LinkedHashMap<>();

        for(String s1: cars){
            if(mp.containsKey(s1.charAt(0)))
                mp.get(s1.charAt(0)).add(s1);
            else {
                ArrayList<String> lst = new ArrayList<>();
                lst.add(s1);
                mp.put(s1.charAt(0),lst);
            }
        }

        System.out.println(mp);

    }
}
