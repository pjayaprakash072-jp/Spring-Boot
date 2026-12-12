import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MethodReff{
  public static void main(String[] args) {
    List<String> l = Arrays.asList("Jayaprakash","Ganesh","Gopi");

    l.stream()
      .map(String::toUpperCase)           //.map( name -> name.toUpperCase())
      .forEach(System.out::println);      //.forEach(name -> System.out.println(name));


      // Constructor reference
      List<Student> students = new ArrayList<>();
      students = l.stream()
                  .map(Student::new)      // map(student -> new Student(student))
                  .peek(obj -> System.out.println(obj.toString()))
                  .collect(Collectors.toList());//.toList();
  }
}

class Student{
  int age;
  String name;
  public Student(String name) {
    this.name = name;
    age = 0;
  }
  @Override
  public String toString() {
    return "Student [age=" + age + ", name=" + name + "]";
  }
}