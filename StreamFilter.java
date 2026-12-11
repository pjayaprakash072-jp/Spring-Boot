import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamFilter {
  public static void main(String[] args) {
    List<Integer> l = Arrays.asList(1,2,3,4,5,6);
    // filter the even nums.
    
    Stream<Integer> s = l.stream()
    .filter(n->n%2 ==0);
    // .filter(p);
    s.forEach(n-> System.out.print(n+" "));         // 2 4 6 
    
    /*
    filter working 
      Predicate<Integer> p = new Predicate<Integer>() {
        
      @Override
      public boolean test(Integer arg0) {
        return arg0 %2 == 0;
      }
    
    };
    // or
      Predicate<Integer> p = (Integer arg0)-> {
        return arg0 %2 == 0;
        };
    // or
      Predicate<Integer> p = arg0->arg0 %2 == 0;
    */
  }
}
