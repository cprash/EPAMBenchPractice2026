package org.example.JavaPrograms;

import java.time.LocalDate;
import java.time.Period;

public class LocalDateAge {
    public static void main(String[] args) {
        LocalDate dob = LocalDate.of(1991, 12, 02);
        Period age = Period.between(LocalDate.now(), dob);

        System.out.println(age);
    }
}
