import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Vector;

class CollectionInterface{
  public static void main(String[] args) {
    Collection<Integer> c = new Vector<>();
    c.add(20);                                      // Add an ele.
    c.add(890);                                   

    c.addAll(Arrays.asList(1,2,3,5,3,5,6));         // Add another collection's eles

    c.remove(20);                                   // Removes ele

    c.removeAll(Arrays.asList(1, 2,3));             // Removes all matching eles.

    c.retainAll(Arrays.asList(5,6,8));              // keeps only common

    System.out.println(c.size() + "  " + c.isEmpty());

    Object[] arr = c.toArray();                 
    Integer [] arr1 = c.toArray(new Integer[0]);     // we are giving the empty bag(empty mongos bag) of type Integer, the toArray will put all elements(mangos) in it and returns.

    Iterator<Integer> it = c.iterator();

    while (it.hasNext()) {
      System.out.println(it.next());
    }

    c.contains(890);                                // Checks ele exists.
    c.containsAll(Arrays.asList(1,2,3,4));          // checks all exists.
    c.clear();                                      // removes all, make the collection empty.


  }
}