
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class DequeueInterface {
  public static void main(String[] args) {
    Deque<Integer> q = new LinkedList<>(Arrays.asList(1,2,3)); // we can use ArrayDequeue as well.

    q.addFirst(99);                   // [99, 1, 2, 3]

    q.addLast(99);                    // [99, 1, 2, 3, 99]

    q.offerFirst(98);                 // [98, 99, 1, 2, 3, 99]

    q.offerLast(98);                  // [98, 99, 1, 2, 3, 99, 98]

    q.removeFirst();                  // [99, 1, 2, 3, 99, 98]

    q.removeLast();                   // [99, 1, 2, 3, 99]

    q.pollFirst();                    // [1, 2, 3, 99]

    q.pollLast();                     // [1, 2, 3]

    System.out.println(q.peekFirst());// 1

    System.out.println(q.peekLast()); // 3

    System.out.println(q);            // [1, 2, 3]


    q.push(99);                       // [99, 1, 2, 3]

    System.out.println(q.pop());      // 99 

    System.out.println(q.peek());     // 1

    Deque<Integer> s = new ArrayDeque<>();

  }
}
