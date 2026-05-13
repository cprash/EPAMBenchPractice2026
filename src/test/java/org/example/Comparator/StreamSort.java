package org.example.Comparator;

import com.google.common.cache.Weigher;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamSort {
    public static void main(String[] args) {
        List<Integer> arr= Arrays.asList(0,2,5,1,2,5,10,22,52);
        Comparator<Integer> comp= (i, j) -> {
            if (i > j)
                return -1;
            else if (j > i)
                return +1;
            else return 0;
        };

        arr.stream().sorted(comp).map((i)->i*3).forEach(System.out::println);
    }
}
