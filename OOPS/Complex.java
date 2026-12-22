package OOPS;

public class ComplexSolu {
  int real;
  int imaginary;
  Complex(int real,int imaginary){
    this.real = real;
    this.imaginary = imaginary;
  }

  public static Complex add(Complex a,Complex b){
    return new Complex((a.real+b.real), (a.imaginary+b.imaginary));
  }

  public static Complex diff(Complex a,Complex b){
    return new Complex((a.real-b.real), (a.imaginary-b.imaginary));
  }

  public static Complex product(Complex a,Complex b){
    return new Complex(((a.real*b.real)-(a.imaginary*b.imaginary)),
     ((a.real*b.imaginary)+(a.imaginary*b.real)));
  }

  // display
  void print(){
    if(real == 0 && imaginary != 0){
      System.out.println("Imaganary: " + imaginary + "i");
    } else if(imaginary == 0 && real != 0){
      System.out.println("real: " + real);
    } else{
      System.out.println("real: " + real +" Imaganary: " + imaginary);
    }
  }
  class solution {
    public static void main(String[] args) {
      
    }
  }
}
