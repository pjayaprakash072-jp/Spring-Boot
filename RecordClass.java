/*
without record class
class Student{
  private String name;
  private  int age;
  public Student(String name, int age) {
    this.name = name;
    this.age = age;
  }
  public String getName() {
    return name;
  }
  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((name == null) ? 0 : name.hashCode());
    result = prime * result + age;
    return result;
  }
  @Override
  public String toString() {
    return "Student [name=" + name + ", age=" + age + "]";
  }
  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    Student other = (Student) obj;
    if (name == null) {
      if (other.name != null)
      return false;
    } else if (!name.equals(other.name))
    return false;
    if (age != other.age)
      return false;
    return true;
  }
  public int getAge() {
    return age;
  }
}

*/ 

// With record class, all needed things are automatically generated
record Student(String name, int age){};


public class RecordClass {
  public static void main(String[] args) {
    Student s1 = new Student("Prakash",23);
    Student s2 = new Student("Prakash",23);
    System.out.println(s1.equals(s2));
    System.out.println(s1.name()+" "+ s1.age());
  }
}
