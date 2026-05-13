package org.example.InterviewMC;

import java.util.List;

public class JavProgram {
    public static void main(String[] args) {
        List<Integer> integers = List.of(-1, 9, 3, -6, 5, 6, 6, 3, -1, 4, 3, 1, 4, 8, -6);
        int count = 0;
        for (int i = 0; i < integers.size(); i++) {
            for (int j = i + 1; j < integers.size() - 1; j++) {
                if (integers.get(i) + integers.get(j) == 2) {
                    count++;
                    System.out.println(integers.get(i) + " " + integers.get(j));
                }
            }
        }
        System.out.println(count);

    }
}
