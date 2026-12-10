import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class ListInterface {
  public static void main(String[] args) {
    List<Integer> l = new ArrayList<>(5);
    l.addAll(Arrays.asList(1,2,3,5,6,6,7,9)); // collection method;


    l.add(0,5);     // it is there in only List (I);

    l.get(0);                                  // gets ele at index 0.

    l.set(0,66);                                // updates ele at index 0.

    l.remove(1);                                // removes ele at index -1

    l.indexOf(6);                               // return first matching index.

    l.lastIndexOf(6);                           // returns the last matching index.

    l.subList(0, l.size());                     // return list or range.
    System.out.println(l.subList(0, l.size()));
    ListIterator<Integer> it = l.listIterator(); // where normal interator will traverse only forward.

    while (it.hasNext()) {                        //forward traverse
      System.out.print(it.next()+" ");
    }
    while (it.hasPrevious()) {                    // backword traverse.
      System.out.print(it.previous()+" ");
    }
    System.out.println(l);
  }
}
