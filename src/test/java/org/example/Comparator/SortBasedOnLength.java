package org.example.Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class SortBasedOnLength {

    public static void main(String[] args) {
        List<String> arrLst = new LinkedList<>();
        arrLst.add("Java");
        arrLst.add("Python");
        arrLst.add("C");

        Collections.sort(arrLst, (String s1, String s2) ->
                {
                    int length1 = s1.length();
                    int length2 = s2.length();

                    if (length1 > length2)
                        return +1;
                    else if (length1 < length2)
                        return -1;
                    else return 0;
                }
        );
        System.out.println(arrLst);
    }


}
