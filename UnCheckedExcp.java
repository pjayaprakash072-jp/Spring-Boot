import java.util.Scanner;

public class UnCheckedExcp {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int a = 10;
    int b = sc.nextInt();
    int arr[] = new int [1];
    String s = null;
    try {
      int c= a/b;

      System.out.println(arr[0]);

      System.out.println(s.length());

    } catch (ArithmeticException e) {

      System.out.println("b can't be 0.");
      
    }catch(ArrayIndexOutOfBoundsException e2){

      System.out.println("Access Range should be within arr range.");
      
    }catch(NullPointerException e3){

      System.out.println("String valuse can't be null");
      
    }catch(Exception e4){

      System.out.println("something went wrong..."+e4);
      
    }finally{
      // we can close the used resources here.
      sc.close();
    }
  }
}
