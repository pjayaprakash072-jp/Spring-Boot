package com.springIoc;

public class Dev {
  Laptop laptop ;
  Dev(Laptop laptop){     // spring pass object of laptop while creating bean we configured in teh xml file.
    this.laptop = laptop;
  }
  public  void  build(){
    System.out.println("Develper building...");
    laptop.code();
  }
}
