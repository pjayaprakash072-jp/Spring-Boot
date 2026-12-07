import java.io.FileNotFoundException;
import java.io.FileReader;
/*
  with the try-catck.
  -------------------
class CheckedExcp{
  public static  void  main(String [] abc){
    try {
      FileReader file = new FileReader("file.txt");
      System.out.println("file opened.");
    } catch (FileNotFoundException e) {
      System.out.println("File not found.");
    }
  }

  */
 // with throws, means we are passing the responsibility for the caller, like this may throws the Exception.
class CheckedExcp{
  public static  void  main(String [] abc) throws FileNotFoundException{
      FileReader file = new FileReader("file.txt");
      System.out.println("file opened.");
  }
}