package org.example.Stream;

import java.util.List;
import java.util.stream.Collectors;

/*
Map used when we want tranformation one to one
flatMap is used in case we are working with nested collections to flaten them
*/
public class MapVsFlatMap {

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Rakesh",
                        List.of("9999878910", "9911223344")),

                new Employee(2, "Mukesh",
                        List.of("9988336677", "8877449933")),

                new Employee(3, "Suresh",
                        List.of("9977446677", "6677558899", "334455677"))
        );

        List<String> collect = employees.stream()
                .flatMap(emp -> emp.getContactNums().stream())
                .collect(Collectors.toList());

        System.out.println(collect);
    }
}
