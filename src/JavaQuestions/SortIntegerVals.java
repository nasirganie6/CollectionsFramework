package JavaQuestions;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class SortIntegerVals {
    public static void main(String[] args) {
/*
* Sorting with lambda
Given a list of tuples [(1, 3), (4, 1), (2, 2)], use a
* lambda expression to sort the list based on the second element of each tuple.*/

        Map<Integer,Integer> integerMap= new HashMap<>();
        integerMap.put(1, 3);
        integerMap.put(4, 1);
        integerMap.put(2, 2);
        integerMap.put(5, 6);
        integerMap.entrySet().stream().sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1,e2)->e1, LinkedHashMap::new))
                .forEach((k,v)-> System.out.println(k+" - "+v)
                );
    }
}
