

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class MapInterface {
  public static void main(String[] args) {
    Map<Integer,String> m = new HashMap<>();

    m.putAll(                                       // {1=jaya, 2=prakash}
      Map.of(
        1,"jaya",
        2,"prakash"
      )
    );
    m.putAll(                                       // {1=jaya, 2=prakash, 3=Ganesh, 4=Gopi}
      Map.ofEntries(
        Map.entry(3, "Ganesh"),
        Map.entry(4, "Gopi")
      )
    );

    m.put(5, "abc");                                // {1=jaya, 2=prakash, 3=Ganesh, 4=Gopi, 5=abc}

    m.get(3);                                       // Ganesh

    m.getOrDefault(6, "Key not exists");            // Key not exists

    m.putIfAbsent(6, "Raju");                       // {1=jaya, 2=prakash, 3=Ganesh, 4=Gopi, 5=abc, 6=Raju}

    m.remove(2);                                    // {1=jaya, 3=Ganesh, 4=Gopi, 5=abc, 6=Raju}

    m.containsKey(0);                               // false

    m.containsValue("Raju");                        // true
    
    Set<Integer> s = m.keySet();                    // [1, 3, 4, 5, 6]

    System.out.println(s);

    Collection<String> c = m.values();              // [jaya, Ganesh, Gopi, abc, Raju]

    Set<Entry<Integer,String>> s2 = m.entrySet();   // [1=jaya, 3=Ganesh, 4=Gopi, 5=abc, 6=Raju]

    for(Map.Entry<Integer,String> entry: m.entrySet()){// we can traverse like this.
      System.out.print(entry.getKey() + " -> " + entry.getValue()+", ");
    }

    m.size();                                       // 5

    m.isEmpty();                                    // false

    m.replace(1,"Jayaprakash");                     // {1=Jayaprakash, 3=Ganesh, 4=Gopi, 5=abc, 6=Raju}
  }
}
