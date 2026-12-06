class A{
  int age = 2;
  public void show(){
    System.out.println("Show in A");
  }
  

  class B{ // inner class.
    public  void  config(){
      System.out.println("config in inner class of B");
    }
  }
}

public class InnerClass {
  public static void main(String[] args) {
    A a = new A();
    A.B b = a.new B();      // creating the object for the Non - static child class B.
                            // we use "a.new B()" because we know that to access every non-static member we need an object here "a"i is object.
    // A.B b = new A.B();   // for static inner class we don't need the object we directly create object for it.
                            // possbile ".class" file for the B class is "A$B.class",check in class folder.
    b.config();
  }
}
