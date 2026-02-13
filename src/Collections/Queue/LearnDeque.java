package Collections.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class LearnDeque {
    public static void main(String[] args) {
        Queue<Integer> linkedList=new LinkedList<>();
        linkedList.offer(2);
        linkedList.offer(9);
        System.out.println(linkedList);

        linkedList.add(8);
        linkedList.add(98);
        System.out.println(linkedList);

      //this will return the top elemts and will not remove from the linked list
      // and will throw exception if the linked list is empty
        System.out.println("queue element() method ::"+linkedList.element());
       System.out.println(linkedList);
        //the below method perfoms same as element() but does not throw exception
        // in case if queue is empty. it will just return false
        System.out.println("queue peek() method ::"+linkedList.peek());
        System.out.println(linkedList);
        /*the remove method will return and remove the first element in the queue and will throw
        * exception in case if queue is empty*/
        System.out.println("queue remove() method ::"+linkedList.remove());
        System.out.println(linkedList);

        /* queue poll method will return and remove the first element of the queue but it does
        * not thorow excpetion in case if queue is empty*/
        System.out.println("queue poll method : "+ linkedList.poll());
        System.out.println(linkedList);

        LinkedList<Integer> ll=new LinkedList<>();

    }
}
