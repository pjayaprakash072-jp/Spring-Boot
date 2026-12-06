
// let take scenario 
// in a office there are Desktops and laptops, the HR must provide either of one to worker to work.
interface Computer{
  void  code();
}
class Desktop implements Computer{
  public void  code(){
    System.out.println("coding in Desktop");
  }
}
class Laptop implements  Computer{
  public  void code(){
    System.out.println("coding in Laptop");
  }
}

class Worker{               // here the worker can use any device type.
  public void  work(Computer device){
    device.code();
  }
}

class InterfaceComputer{
  public static void main(String[] args) {
    Computer device;
    device = new Desktop();


    Worker w = new Worker();
    w.work(device);           // take this device and work.
  }
}
