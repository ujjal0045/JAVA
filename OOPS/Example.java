package OOPS;

public class Example {
  public static void main(String[] args) {
    Pen p1 = new Pen();
    p1.setColor("Yellow");
    p1.setTip(5);
    System.out.println("Pen color:  " + p1.color + ", pen tip: " + p1.tip);
    
    // if we are trying to set password outside the class then we can't do - a1.password = "1234";
    
  }
}


class Pen{
  String color;
  int tip; // the thickness of a pen
  String getter(){
    return color;
  }
  void setColor(String color){
    this.color = color;
    System.out.println("Color is set successfully");
  }
  void setTip(int tip){
    this.tip = tip;
    System.out.println("Tip is set successfully");
  }
}

