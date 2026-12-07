/*
enum Status{
  SUCCESS,FAILED,PENDING,RUNNING        // we can use lowecase as well, these are named constants.
}
public class Enum {
  public static void main(String[] args) {



    Status s = Status.RUNNING;
    System.out.println(s);            // SUCCESS.
    System.out.println(s.ordinal());  // index of SUCCESS.


    Status[] all = Status.values();   // getting all the objects.
    System.out.println(all[0]);


    // comparing 
    if(s == Status.RUNNING) System.out.println("Running...");
    // using switch 
    switch (s) {
      case RUNNING:
        System.out.println("Running...");
        break;
    
      default:
        break;
    }
  }
}
*/
// with constructor.
enum Status{
  SUCCESS(200),FAILED(400),PENDING,RUNNING;

  private int code;
  Status(int code){         // these constructors are used by the jvm while creating the enum objects,here SUCCESS,PENDING.....
    this.code = code;
  }
  // default one
  Status(){
    code = 100;
  }

  public int getCode() {
    return code;
  }
  public void setCode(int code) {
    this.code = code;
  }

}

public class Enum {
  public static void main(String[] args) {
    Status s = Status.PENDING;
    s.setCode(700);                       // setting code for status. explecitly.
    System.out.println(s.getCode());
  }
}

