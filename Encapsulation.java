class Student{
  private String name;
  private int age;
  public Student() {      
    System.out.println("Default Constructor.");              // Defaule Constructor.
  }
  public Student(String name, int age) {                     // parameterized Constructor.
    this.name = name;
    this.age = age;
  }
  public String getName() {
    return name;
  }
  public int getAge() {
    return age;
  }
  public void setName(String name) {
    this.name = name;
  }
  public void setAge(int age) {
    this.age = age;
  }
  
}
//Ecapsulation is the process of binding data members  and methods into single unit
// and restricting direct access to the data using access modifiers like "private."
public class Encapsulation {
  public  static  void  main(String abc[]){



    Student s1 = new Student();

    System.out.println(s1.getAge()+" "+s1.getName()); // 0 null - initial values.
    
    s1.setAge(2);
    s1.setName("jaya");
    System.out.println(s1.getAge()+" "+s1.getName()); 
    

    Student s2 = new Student("prakash",11);
    System.out.println(s2.getAge()+" "+s2.getName());
    
  }
}
