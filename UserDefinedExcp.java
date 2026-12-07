import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidAmtException extends Exception{
  InvalidAmtException(String msg){
    super(msg);
  }
}
class InsufficientBalance extends Exception{
  InsufficientBalance(String msg){
    super(msg);
  }
}

class Bank{
  int balance;
  Bank(int n){
    balance = n;
  }
  void withdarw(int amount) throws InvalidAmtException, InsufficientBalance
  {
    if(amount < 1)
      throw new InvalidAmtException("Amout should be greater than 0.");

    if(amount > balance) 
      throw new InsufficientBalance("Insufficient balance!");

    System.out.println("Amount withdraw successfylly, Remaining balance:"+( balance-amount));
  }
}
public class UserDefinedExcp {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    try {
      if(!sc.hasNextInt()){
        throw new InputMismatchException("Please enter the valid number");
      }

      int amt = sc.nextInt(); // to check the type entered we have to use after check like sc.hasNextInt()

      Bank b = new Bank(200);

      b.withdarw(amt);

    } catch (InvalidAmtException invlaid) {
      System.out.println(invlaid.getMessage());
    }catch(InsufficientBalance insuffent){
      System.out.println(insuffent.getMessage());
    }catch(Exception e) {
      System.out.println(e.getMessage());
      e.printStackTrace();
    }finally{
      sc.close();
    }
  }
}
