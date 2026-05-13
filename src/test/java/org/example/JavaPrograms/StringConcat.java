package org.example.JavaPrograms;

public class StringConcat {

    private static String testString(String s1, String s2)
    {
        StringBuilder sb1 = new StringBuilder();
        int l1 = s1.length();
        int l2 = s2.length();

        if(l1==l2)
            sb1.append(s1).append(s2);
        else if (l1>l2) {
            sb1.append(s1.substring(l1-l2)).append(s2);
        }
        else if (l2>l1){
            sb1.append(s1).append(s2.substring(0,l1));
        }

        return sb1.toString();
    }


    public static void main(String[] args) {
        System.out.println(testString("Hello", "Hi"));
        System.out.println(testString("Hi", "Hello"));
        System.out.println(testString("hey","hey"));


    }
}
