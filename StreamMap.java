import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamMap {
  public static void main(String[] args) {
    
    List<Integer> l = Arrays.asList(1,2,3,5,6);
    // map every element to 2 times

    Stream<Integer> s = l.stream()
                        .map(n -> n*2);
                        // .map(fun);

    l = l.stream()
          .map(n -> n*2)
          .toList();                        // returns un modifialbe list.
          //.collect(Collectors.toList());  // return modifiable list, like we can perform .add,.remove...
    l.forEach(n -> System.out.print(n+" ")); // 2 4 6 10 12 
    // s.forEach(n -> System.out.print(n+" ")); // 2 4 6 10 12 
    



    /*
    Map Working

    Function<Integer,Integer> fun = new Function<Integer,Integer>() {
      
      @Override
      public Integer apply(Integer arg0) {
        return arg0*2;
      }
    };
    // or
    Function<Integer,Integer> fun = (Integer arg0)-> {
        return arg0*2;
      };
      // or
    Function<Integer,Integer> fun = arg0 -> arg0*2;
  */
  }
}
