class A{
  public A(){
    System.out.println("Super class default constructor");
  }
  public A(int n){
    System.out.println("Super class parameterized constructor");
  }
  public  int add(int n1, int n2){
    return n1+n2;
  }
}
class B extends A{
  public B(){
    //super(); // by default every constructor have the "super()-> refers to constructor of parent ie A()" method immidiately.
    //this(5); // refers the constructor of same class ie B(int n).
    System.out.println("child class of A default constructor.");
  }
  public B(int n){
    //super(n);// refers to parameterized constructor of parent ie A(int n).
    //this();// refers the constructor of the same class ie B().
    System.out.println("child class of A parameterized Construtor.");
  }

  public  int add(int n1, int n2){ // method overriding, we are overriding the parent add().
    return n1+n2+1; 
  }
  public  int add(int n1, int n2, int n3){ // overLoading, here we use same method with different signature.
    return n1+n2+n3;
  }
}
class Inheritance{
  public static void main(String[] args) {
    B b = new B();
    System.out.println(b.add(1,2));
    System.out.println(b.add(1,3,5));
    

  }
}
