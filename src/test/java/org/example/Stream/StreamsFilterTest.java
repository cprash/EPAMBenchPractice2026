package org.example.Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StreamsFilterTest {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Rahul", "as", "a", "Four");

        Predicate<String> pred = (str)-> str.length()>3;
        List<String> collect = list.stream().filter(pred).collect(Collectors.toList());
        System.out.println(collect);

        Function<String,String> func = (str1)-> str1.toUpperCase();
        List<String> collect1 = list.stream().map(func).collect(Collectors.toList());
        System.out.println(collect1);


    }
}
