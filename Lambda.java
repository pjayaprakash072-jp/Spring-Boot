
/* 
WITHOUT LAMBDA EXPRESSION( SEPERATE CLASS OR INNER CLASS - used to implement abstract method "doWork")
=========================================================
1. SEPERATE CLASS
-------------------
@FunctionalInterface // this tell the JVM it is a SAM(Single Abstract Method interface).
interface Work{
  void doWork();
}

class Employee implements Work{
  public  void doWork(){
    System.out.println("doing Work...");
  }
}

public class Lambda {
  public static void main(String[] args) {
    
  Work obj = new Employee();
  obj.doWork();
  }
}


2. INNER CLASS
------------------
interface Work{
  void doWork();
}

public class Lambda {
  public static void main(String[] args) {
    
    Work obj = new Work(){
      public  void  doWork(){
        System.out.println("doing work...");
      }
    };
    obj.doWork();
  }
}
*/


// Lambda Expressions.
@FunctionalInterface 
interface Work{
  void doWork();
}
interface Calc{
  int add(int a, int b);
}
public class Lambda {
  public static void main(String[] args) {
    /*  Work obj = () -> {
      System.out.println("doing work...");
      }
      Or
    */
    Work obj = () -> System.out.println("doing work...");
    obj.doWork();


    // with variables.
    /*
    Calc c = (a,b) -> {
      return a+b;
    };
    Or
    */

    Calc c = (a,b) -> a+b;
    System.out.println(c.add(1,2));
  }
}
