// abstract keyword is used to make a class /method abstract.
// we can't create object for abstract class
// all subclass of the abstract class must give the body of the abstract class.
abstract class Atm{
  abstract void withdraw(int amt);
}
class Sbi extends  Atm{
  public  void withdraw(int amt){
    System.out.println("Sbi withdraso successful"+ amt );
  }
}
public class Abstraction {
  public static void main(String[] args) {
    Atm a = new Sbi();
    a.withdraw(0);
  }
}