import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class StreamAPI{
  public static <T> void main(String[] args) {
    List<Integer> l = Arrays.asList(1,2,3,4,5);

    // double the even nums, and sum it
    int total = l.stream()
                  .filter(n->n%2 ==0)
                  .map(n->n*2)
                  .reduce(0, (sum,ele)->sum+ele);

    System.out.println(total);

    /*
    Stream<Integer> s = l.stream();
    Stream<Integer> s1 = s.filter(n-> n%2 ==0);
    Stream<Integer> s2 = s1.map(n->n*2);
    int total= s2.reduce(0,(sum,num) -> sum+num );
    System.out.println(total);
    */

    // s2.forEach(n->System.out.println(n));

    List<Integer> l1 = Arrays.asList(1,2,3,4);
    l1.stream().filter(n -> n%2==0).forEach(n->System.out.print(n+" "));

    l1.stream().map(n -> n*2 +" ").forEach(System.out::print);    // 2 4 6 8 , because with method reference  we can't include the space(" ")

    l1.stream().mapToInt(n->n).forEach(System.out::println);

    System.out.println(l1.stream().mapToDouble(n->n).max());      // 4
    System.out.println(l1.stream().mapToDouble(n->n).min());      // 1


    l1.stream().sorted().map(n->n+" ").forEach(System.out::print);// 1 2 3 4 , map add's space
    l1.stream().sorted(Comparator.reverseOrder()).map(n->n+" ")   // 4 3 2 1 , map add's space
    .forEach(System.out::print);

    List<List<Integer>> l2 = Arrays.asList(                       // [[1, 2], [3, 5], [56]]
      Arrays.asList(1,2),
      Arrays.asList(3,5),
      Arrays.asList(56)
    );
    System.out.println(l2);
    List<Integer> l4 = l2.stream().flatMap(l3 -> l3.stream()).collect(Collectors.toList()); // 1,2,3,5,56 as single list.

    l4.stream().limit(4).forEach(System.out:: println);         // prints only 4 vlaues
    l4.stream().skip(2).limit(3).forEach(System.out::print);    // skips 2 and prints next 3
    long odds = l4.stream().filter(n-> n%2 != 0).count();       // 3

    System.out.println("Use of peek:");
    int totalOfEven = l4.stream()
                  .filter(n -> n%2 != 0)
                  .peek(n -> System.out.print(n+" "))         // used to see intermediate.1 3 5 
                  .reduce( 0, (sum,ele)-> sum+ele);
    System.out.println(totalOfEven);                           // 9
  }
}