// Example for Multi Threading and Thread safety.
class Order{
  private boolean orderPlaced = false;              // shared variable for both customer, and kitchen

  
  synchronized void placeOrder(){                   // Customer places order, sycnhronized make thread safe,

    System.out.println("Customer: Placing order....");
    orderPlaced = true;
    System.out.println("Customer: Order placed!");

    notify();                                       // Notify the waiting Kitchen thread.
  }

  synchronized void prepareOrder(){                 // Kitchen waits for order.
    System.out.println("Kitchen: Waiting for order...");
    try {
      while (!orderPlaced) {                        // Wait until customer places order.
        wait();                                     // here the kitched thread locks "orderPlaced object" and checks and release lock, so that other threads can us this variable.
      }
      System.out.println("Kitchen: order received!");
  
      Thread.sleep(2000);
  
      System.out.println("Kitchen: Order prepared!");
    } catch (Exception e) {
      System.out.println(e);
    }
  }
}
public class ThreadSafety {
  public static void main(String[] args) throws InterruptedException {
    
    Order order = new Order();

    Thread kitchen = new Thread(()->{                     // Thread 1: Kitchen
      order.prepareOrder();
    });

    Thread customer = new Thread(()->{                    // Thread 2: Customer
      
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) {
        System.out.println(e);
      }

      order.placeOrder();
    });
    // Start both threads.
    customer.start();
    kitchen.start();

    // main thread waits for both threads.
    kitchen.join();
    customer.join();

    System.out.println("Order processed successfully!");
  }
}
