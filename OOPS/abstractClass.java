package OOPS;

public class abstractClass {
  public static void main(String[] args) {
    Houre h = new Houre();
    h.eat();
    h.walk();
    System.out.println(h.color);

    /*  Chicken c = new Chicken();
        c.eat();
        c.walk();   */

    // what is use of abstraction here
    // -> it provide a idea for each animal like here we create walk to understand each animal have idea to create each walk() to run like hource have 4 legs chicken have 2 legs.
  }
}

abstract class Animal{
  String color;
  // constructor
  Animal(){
    color = "brown";
  }
  void eat(){
    System.out.println("animal is eating");
  }
  // abstract methods
  abstract void walk();
}

class Houre extends Animal{
  void changeColor(){
    color = "Dark brown";
  }
  void walk(){
    System.out.println("Walking on 4 legs");
  }
}
class Chicken extends Animal{
  void walk(){
    System.out.println("WAlking on 2 legs");
  }
}