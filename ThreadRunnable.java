public class ThreadRunnable {
  public static void main(String[] args) {
    Runnable obj = () ->{                       // Runnable is a Functional interface, so we can use the lambda expressions here.
      for(int i =0 ;i<5;i++){
        System.out.println("Thread 1");
      }
    };
    
    Thread t1 = new Thread(obj);
/*
    Runnable obj1 = () -> {                     
      for(int i =0 ;i<5;i++){
        System.out.println("Thread 2");
      }
    };
    Thread t2 = new Thread(obj1);
*/
    Thread t2 = new Thread(()->{    // we can directly pass task without passing object.
      for(int i =0;i<5;i++){
        System.out.println("Trread 2");
      }
    });
    t1.start();
    t2.start();
  }
}
