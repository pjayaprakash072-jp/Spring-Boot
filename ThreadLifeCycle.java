
public class ThreadLifeCycle {
  public static void main(String[] args) throws InterruptedException {


    Thread t1 = new Thread(()->{

      try {
        System.out.println("Thread is running...");

        Thread.sleep(2000);

        System.out.println("Task is completed!");

      } catch (InterruptedException e) {
        System.out.println(e);
      }

    });

    // 1. NEW state
    System.out.println("State: " + t1.getState());

    // 2. Start thread
    t1.start();

    // 3.Runnable or Timed_waiting
    Thread.sleep(500);
    System.out.println("State: " + t1.getState());
    
    //4. Wait for thread to complete.
    t1.join();

    // 5. TERMINATING thread.
    System.out.println("State: " + t1.getState());
  }
}

/*
Explanation

1. Create Thread: new Thread(), creates a thread object.It's state is NEW.
2. Start Thread : t1.start(), starts a  new thread and executes Lambda Expression (run()).
3. Sleep        : Thread.sleep(2000), pauses t1 thread for 2 seconds. Its state becomes TIMED_WAITING
4. Main Sleep   : Thread.sleep(500), paused the main thread, allows the t1 thread to continew execution. After o.5sec, main checks t1's state.
5. join         : t1.join(), makes the main thread wait until t1 conmpletes.
6. Terminated   : After t1 finished execution, its state becomes TERMINATED.

*/
