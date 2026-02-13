package lambdaexpression;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class SaperateZerosFromOthers {
    public static void main(String[] args) {
        List<Integer> integerList=  List.of(1,4,5,3,4,5,0,9,8,0,3,0,0);

        integerList.stream().filter(p->!p.equals(0)).toList();
        List<Integer> sortedList= Stream.concat(integerList.stream().filter(p->p.equals(0)),
                integerList.stream().filter(p->!p.equals(0))).toList();
        System.out.println(sortedList);
    }
}
