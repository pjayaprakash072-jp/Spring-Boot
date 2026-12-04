class A{
  A(){
    System.out.println("Object Created.");
  }
  public void show(){
    System.out.println("showing....");
  }
}
public class Obj {
  public static  void  main(String [] abc){
    new A();            // anonymous(not stored in main stack) object - it will be creaed in heap memory but can't use further.
    new A().show();     // anonymous(not stored in main stack) object - we call methods once, we can't use furter.
    A a;
    a = new A();        // refereced object( stored in main stack) - we can use further.
    a.show();
  }
}
