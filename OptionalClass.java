import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalClass {
  public static void main(String[] args) {
    List<String> l = Arrays.asList("Prakash","Gopi","Ganesh");
    // Find word that contains x ,if not print not present.
    Optional<String> name = l.stream()
                    .filter(str -> str.contains("x"))
                    .findFirst();                       // findFirst will return the Optional type.
    System.out.println(name.orElse("Not present!"));    // Not present!


    Optional<String> s = Optional.of("java");           // Optional[java]

    System.out.println(s);
    Optional<String> s1 = Optional.ofNullable(null);    // Optional.empty
    System.out.println(s1);
    Optional<String> s2 = Optional.empty();             // Optional.empty
    System.out.println(s2);
    System.out.println(s2.isPresent());                 // flase
    s.ifPresent(str -> System.out.println(str));        // Java
    System.out.println(s.map(str -> str.toUpperCase()));//Optional[JAVA]
    System.out.println(s.map(str -> str.toLowerCase()).get());// java
  }
}

