/*
There are 4 methods with bodies.
1. Default method(java 8)       : Has a body and can accessed using  the implementing class object.
2. Static method (java 8)       : Belongs to  the interface and is called using the interface name.
3. Private methods(java 9)      : Used only inside the interface.
4. Private static Method(java 9): static method used only inside the interface. 
 */ 

interface A{
  default void show(){
    System.out.println("Default method");
  }
  static  void  display(){
    System.out.println("Static method");
  }
  private void msg(){
    System.out.println("Private method");
  }
  private static  void print(){
    System.out.println("Private static method");
  }
  default void test(){
    msg();
    print();
  }
}
class B implements  A{

}
public class InterfaceBody {
  public static void main(String[] args) {
    A a = new B();
    // A a = new A(){}; // creating object using anonymous class of interface A.
    a.show();
    A.display();
    a.test();

  }
}
