package Collections.List;

import java.util.*;

public class LearnLists {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(22);
        list.add(99);
        System.out.println(list);

        List<Integer> newList= new ArrayList<>();
        newList.add(99);
        newList.add(55);
        list.addAll(newList);
        System.out.println(list);

        System.out.println(list.get(4)  );
        System.out.println(list.contains(55));

        List<Integer> list3=new ArrayList<>();
        list3.add(22);
        list3.add(57);
        list3.add(99);
        list3.add(64);

        ListIterator<Integer> li=list.listIterator(list.size());

        while(li.hasPrevious())
        {

            System.out.println( "*"+li.previous());
        }
      //  list.removeAll(list3);
        System.out.println(list);

        printReverse();


    }

    public static void printReverse(){
        List<String> list = new ArrayList<>(List.of("A", "B", "C", "D"));

        ListIterator<String> it = list.listIterator(list.size()); // start at end

        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
    }
}
