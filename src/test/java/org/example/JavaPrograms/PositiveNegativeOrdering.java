package org.example.JavaPrograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PositiveNegativeOrdering {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, -1, 5, 6, -4, 8, -2);

        List<Integer> l1 = list.stream().filter(n -> n > 0).collect(Collectors.toList());
        List<Integer> l2 = list.stream().filter(n -> n < 0).collect(Collectors.toList());

        l1.addAll(l2);
        System.out.println(l1);
    }
}
