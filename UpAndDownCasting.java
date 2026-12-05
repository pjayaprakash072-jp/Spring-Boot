// Type casting in java opps 
// 1. Down casting
// 2. Up casting.

class Calc{
  public  void add(int a, int b){
    System.out.println(a+b);
  }
}
class AdvCalc extends  Calc{
  public  void add(int a, int b){
    System.out.println("Add : "+(a + b));
  }
  public  void sub(int a, int b){
    System.out.println(a-b);
  }
}
public class UpAndDownCasting {
  public static void main(String[] args) {
    Calc obj = (Calc) new  AdvCalc();// Down casting, it will happen by default, like without (Calc), because the AdvCalc is subClass it.
    obj.add(1,2);               // we can call only all methods in sub class of "AdvCalc()" which are also exists in parent class "Calc", 
                                     //but we can't call child specific methods.
    
    AdvCalc obj1 = (AdvCalc) obj;    // Up casting, Here we can call all methods of the subClass.
    obj1.add(1,5);
    obj1.sub(1,3);
    
  }
}
