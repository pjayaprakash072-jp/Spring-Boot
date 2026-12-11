import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
public class ComparatorInterface {
  public static void main(String[] args) {

// Example 1.
    List<Integer> l = new ArrayList<>(Arrays.asList(12, 51 ,87 ,69 ,36 ,54)); // sort according to 1's place value.
  
    Comparator<Integer> com = new Comparator<Integer>() {
      public int compare( Integer arg0,Integer arg1){
  
          return arg0%10 > arg1%10 ? 1:-1;
      };
      
    };
    Collections.sort(l,com);                                  // [51, 12, 54, 36, 87, 69]
  /*
    Collections.sort(l, (a,b)->{
      return a%10 > b%10 ? 1:-1;
    });                                                       // [51, 12, 54, 36, 87, 69] => sorted according to unit's place.
  
  */

// Example 2. - Workign with objects.

    List<Student> s = new ArrayList<>();
    s.add(new Student(40, "Jayaprakash"));
    s.add(new Student(39, "Ganesh"));
    s.add(new Student(80, "Gopi"));
    
    System.out.println(s);                          // [Student [age=40, name=Jayaprakash], Student [age=39, name=Ganesh], Student [age=80, name=Gopi]]

    /*
    Student [age=40, name=Jayaprakash]
    Student [age=39, name=Ganesh]
    Student [age=80, name=Gopi]
    */


    /*
    1. Anonymous class one
    ----------------------
    Comparator<Student> comps = new Comparator<Student>() {
      
    @Override
    public int compare(Student arg0, Student arg1) {
      return arg0.age> arg1.age ? 1: -1;
    }
    };

    2. Lambda Expression one 
    -----------------------
    Comparator<Student> comps = (arg0, arg1)-> {
      return arg0.age> arg1.age ? 1: -1;
    };
    3. less code Lambda Expression one 
    -----------------------------------
    Comparator<Student> comps = (arg0, arg1)-> arg0.age> arg1.age ? 1: -1;
*/
    Collections.sort(s,(arg0, arg1)-> arg0.age> arg1.age ? 1: -1); 
        /*
        Student [age=39, name=Ganesh]
        Student [age=40, name=Jayaprakash]
        Student [age=80, name=Gopi]
        */
  }
  
}


class Student{
  int age;
  String name ;
  
  public Student(int age, String name) {
    this.age = age;
    this.name = name;
  }

  public String toString() {                             
    return "Student [age=" + age + ", name=" + name + "]";
  }
/*
without @overriding toStiring() - [Student@251a69d7, Student@7344699f, Student@6b95977]
with  @overriding toString()    - [Student [age=40, name=Jayaprakash], Student [age=39, name=Ganesh], Student [age=80, name=Gopi]]
*/

}

