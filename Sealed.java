sealed class Vehicle permits Car,Bike{

}

final class Car extends  Vehicle{

}
non-sealed class Bike extends  Vehicle{
  
}
class TwoWeeler extends  Bike{

}
//================================
sealed interface College permits Hostel{

}
non-sealed class Hostel implements College{

}
public class Sealed {
  public static void main(String[] args) {
    
  }
}
