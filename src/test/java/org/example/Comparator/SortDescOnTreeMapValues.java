package org.example.Comparator;

import java.util.*;

public class SortDescOnTreeMapValues {

    public static void main(String[] args) {
        Map<String, String> objectObjectTreeMap = new LinkedHashMap<>();
        objectObjectTreeMap.put("A", "Rahul");
        objectObjectTreeMap.put("B", "Jyotika");
        objectObjectTreeMap.put("C", "Manan");

        LinkedList<Map.Entry<String,String>> linkdEntrySet = new LinkedList<>(objectObjectTreeMap.entrySet());

        Collections.sort(linkdEntrySet, (set1, set2)->{
            if(set1.getValue().compareTo(set2.getValue())>1)
                return +1;
            else if (set1.getValue().compareTo(set2.getValue())<1)
                return -1;
            else return 0;
        }
        );
        Map<Object, Object> objectObjectLinkedHashMap = new LinkedHashMap<>();
        for(Map.Entry<String,String> me: linkdEntrySet)
             objectObjectLinkedHashMap.put(me.getKey(),me.getValue());

        System.out.println(objectObjectLinkedHashMap);


    }

}
