// Generic class is class that accepts data types as parameters.
class Box<t>{                                     // t is a type parameter.
  t var;                                          // type of t is decided while using( creating object).
  Box(t var){                                     // her we can use t type in methods directly, because we used the mentioned t in class level
    this.var = var;
  }
  t get(){
    return var;
  }
}
// Bounded Types :- Restrics T to only work with subclass of Number like Integer, Double, Float...5
class Calc<T extends  Number> {
  T a,b;
  Calc(T a, T b){
    this.a = a;
    this.b = b;
  }
  void add(){
    System.out.println(a.doubleValue()+ b.doubleValue());     // addition won't work for Generic types, so we conver the into premitive types.
  }
}

public class Generics {

  // Generic method. 
  public  static <X> void printArray( X [] arr){ // we use <X> because for class lever <X> is not there.
    for(X val : arr){
      System.out.println(val);
    }
  }
  public static void main(String[] args) {    

    Box<Integer> b = new Box<>(8);          // here t becomes "Integer".
    System.out.println(b.get());


    Box<String> s = new Box<>("Hello");     // here t becomes "String".
    System.out.println(s.get());


    String [] arr1 = new String[2];
    arr1[0] = "jaya"; arr1[1] = "prakash";
    printArray(arr1);                            // here we can use the same method for different data types.

    Integer [] arr2 = new Integer[2];
    arr2[0] = 2; arr2[1] = 4;
    printArray(arr2);

    Calc<Integer> c = new Calc<>(2,5);
    c.add();

    Calc<Double> d = new Calc<>(2.5,4.5);
    d.add();


  }
}
