package JavaQuestions;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.stream.Collectors;

/*	We have one map with a string key and integer value
 needs to sort the map by value not key (not using java 8 features only)*/
public class SortedMapByVals {
    public static void main(String[] args) {
        Map<String,Integer> mapVal=new HashMap<>();
        mapVal.put("A",34);
        mapVal.put("H",32);
        mapVal.put("B",22);
        mapVal.put("J",38);
        mapVal.put("G",11);
        mapVal.put("K",30);
        mapVal.put("F",34);
        mapVal.put("E",21);
        mapVal.put("D",97);


   Map<String,Integer> sortedByVal=  mapVal.entrySet().stream().sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(v1,v2)->v1, LinkedHashMap :: new ));
        System.out.println(sortedByVal);
        sortedByVal.forEach((k,v)-> System.out.println(k+" - "+v));

    }

}
