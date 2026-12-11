
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CollectionsClass {
  public static void main(String[] args) {
    List<Integer>  l= new ArrayList<>(Arrays.asList(3,4,12,3,5,2));

    Collections.sort(l);                            // [2, 3, 3, 4, 5, 12]                  

    Collections.sort(l,Collections.reverseOrder()); // [12, 5, 4, 3, 3, 2]   
    
    Collections.reverse(l);                         // [2, 3, 3, 4, 5, 12]                      
    
    Collections.binarySearch(l, 3);                 // 2  => used the binary search algo return whenmatched, not like particular ind.

    Collections.swap(l, 0, 1);                      // [3, 2, 3, 4, 5, 12]

    Collections.shuffle(l);                         // [4, 2, 12, 5, 3, 3]                       

    Collections.frequency(l, 3);                    // 2

    Collections.min(l);                             // 2 

    Collections.max(l);                             // 12   

    Collections.fill(l,5);                          // [5, 5, 5, 5, 5, 5]

    // Sorting using the comparator.

  }
  
}



