import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class QueueInterface{
  public static void main(String[] args) {
    Queue<Integer> q = new LinkedList<>();
    q.addAll(Arrays.asList(1,2,3,5));   // [1, 2, 3, 5], Collection (I) method.

    q.offer(23);                        // [1, 2, 3, 5, 23]

    System.out.println(q.peek());       // head ele 1.

    System.out.println(q.poll());       // remove ele 1.

    System.out.println(q);              // [2, 3, 5, 23]
  }
}