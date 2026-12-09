import java.io.FileReader;
import java.io.IOException;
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
  public static  void  main(String [] abc) throws IOException{ // this is bad practice, because the JVM knows main will throw exception but it won't handle, app may crash.
      FileReader file = new FileReader("file.txt");                      // the real use of "throws" is to tell caller method to handle or pass.
      System.out.println("file opened.");
      file.close();
  }
}