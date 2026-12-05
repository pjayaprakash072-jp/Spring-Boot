
import java.util.ArrayList;

class BoxingUnboxing{
  public static void main(String [] abc){
    ArrayList<Integer> l = new ArrayList<>();    // this List stores only Integer objects.
    int a = 2;                                   // normal premitive datatype.
      //  Integer num = new Integer(a); // boxing ie permitive data -> object(box)- decrypted.
      //  Integer num = Integer.valueOf(a);// boxing modern one.
      //   Integer num = a; // auto-boxing.
    l.add(a);

      // Integer number1 = Integer.valueOf(5);
      // int number2 = number1.intValue(); // unboxing.
    int ele = l.get(0);  // auth-unboxing , element in the ArrayList is object, we are making Integer(object) -> premitive datatype (int), it is called auth-unboxing.

    System.out.println(ele);
  }
}