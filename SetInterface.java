import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class SetInterface {
  public static void main(String[] args) {
    
    Set<Integer> s = new HashSet<>();
    s.addAll(Arrays.asList(1,2,3,5,5,5,5,5));       // Collectiom(I) method.

    s.add(1);                                       // Adds if ele is not presnet.

    System.out.println(s.contains(1));              // checks ele contains or not
    System.out.println(s.containsAll(
      Arrays.asList(1,2,3))                         // checks all eles are there or not.
    );

    System.out.println(s.size());                   // return size.
    s.remove(1);
    s.removeAll(Arrays.asList(1,2,3));              // Collection(I) method.
    System.out.println(s.size());
    s.clear();                                      // removes all ele.
    System.out.println(s.size());                   // size : 0
    // useful Mathematical operations.

    Set<Integer> s1 = new LinkedHashSet<>();
    s1.addAll(Arrays.asList(1,2,3,4,5,6,7));

    Set<Integer> s2 = new HashSet<>();
    s2.addAll(Arrays.asList(4,5,6,7,8,9));
    // these operation will modify the s1, Does not create seperate set.
    s1.removeAll(s2);
    System.out.println(s1);                           // Difference(A-B), Collection(I) method.

    s1.addAll(s2);
    System.out.println(s1);                           // Union, Collection(I) method.

    s1.retainAll(s2);
    System.out.println(s1);                           // Intersection.Collection(I) method.


  }
}
