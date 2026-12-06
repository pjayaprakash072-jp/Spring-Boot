//Anonymous inner class is inner class in java, not having class name.
// we use Anonymous inner class when we want to override one's behaviour only once in a while.
// we can use the Anonymous inner class to implement the abstract methods, without needing the another class(subclass).
// we can inherintance here and over ride, but we use the inheritance when we want to use the behavious many times, so for only one time we use the anonymous inner class.


abstract class X{
  public abstract void hello();
}


class A{
  public  void  show(){
    System.out.println("show in A");
  }
  public  void abc(){
    System.out.println("ABC in A");
  }
}
public class AnonymousInnerClass {
  public static void main(String[] args) {

    A obj = new A(){
      @Override 
      public  void show(){
        System.out.println("show in anonymous Inner class");
      }
    };

    obj.abc();
    obj.show();


    X obj1 = new X(){
      public void  hello(){
        System.out.println("Say Hello");
      }
    };
    obj1.hello();
  }
}
