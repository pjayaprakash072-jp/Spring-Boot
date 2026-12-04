
class Student{
  String name;
  int age;
  public void getDetails(){
    System.out.println("Name: "+name+" "+ "Age: "+age);
  }
}

class ObjClass{
  public static void main(String[] args) {


    Student s1 = new Student();
    s1.name = "jayaprakash";
    s1.age = 23;



    Student s2 = new Student();
    s2.name = "prakash";
    s2.age = 11;

    Student [] students = new Student[2];
    students[0] = s1;
    students[1] = s2;
    for(Student s:students) s.getDetails();
  }
}