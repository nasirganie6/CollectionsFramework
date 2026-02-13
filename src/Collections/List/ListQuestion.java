package Collections.List;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/*Given a list of positive and negative numbers and zeros , we need to move the zeros to one and
* and the sequence of rest of numbers shouldnot change */
public class ListQuestion {
    public static void main(String[] args) {
        List<Integer> list=List.of(1,0,2,-7,-4,0,9,5,3,0,0);

      List<Integer> seqList= Stream.concat(list.stream().filter(n->n.equals(0)),list.stream().filter(n->n!=0)).toList();
        System.out.println(seqList);


        List<Integer> zeros=list.stream().filter(n->n.equals(0)).toList();
        List<Integer> nums=list.stream().filter(n->n!=0).toList();
        List<Integer> finalList=new ArrayList<>();
        finalList.addAll(zeros);
        finalList.addAll(nums);
        System.out.println(finalList);
    }
}
