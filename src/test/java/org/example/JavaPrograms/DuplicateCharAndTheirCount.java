package org.example.JavaPrograms;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;

public class DuplicateCharAndTheirCount {

    private static void testOccurences(String scanner) {

        Consumer<String> cons1 = (s1) -> {
            Map<Character, Integer> mp1 = new LinkedHashMap<>();
            for (Character s2 : s1.toCharArray()) {
                if (mp1.containsKey(s2))
                    mp1.put(s2, mp1.get(s2) + 1);
                else
                    mp1.put(s2, 1);
            }
            System.out.println(mp1);

            System.out.println("Maximum Character : ");

            Integer max = Collections.max(mp1.values());
            for(Map.Entry<Character,Integer> entry : mp1.entrySet()){
                if(entry.getValue()==max)
                    System.out.println(entry.getKey());
            }
        };

        cons1.accept(scanner);
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter String : ");
        testOccurences(scanner.nextLine());
    }


}
