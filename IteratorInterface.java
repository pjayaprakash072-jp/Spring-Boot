import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class IteratorInterface {
  public static void main(String[] args) {
    List<Integer> l = new ArrayList<>();
    l.add(2);
    l.add(5);
    

    // using for-each loop
    for(int x: l) System.out.println(x+" ");

    // using Iterator
    Iterator<Integer> it = l.iterator();              // list have have the iterator() method of tyep Iterator.
    while (it.hasNext()) {                            // hasNext() - checks whether next element is ther or not.  
      System.out.println(it.next());                  // next()    - Returns the next element
    }


    // using forEach
    l.forEach(x-> System.out.println(x));


    /*

    Consumer<Integer> consumer = new Consumer<Integer>() {

      @Override
      public void accept(Integer arg0) {
        System.out.println(arg0);
      }
    };
    
    // or
    Consumer<Integer> consumer = (Integer arg0) -> {
        System.out.println(arg0);
      };
      // or
      Consumer<Integer> consumer = (Integer arg0) -> System.out.println(arg0);
      // or
      Consumer<Integer> consumer = arg0 -> System.out.println(arg0);
    l.forEach( consumer);
    */
  }
}
