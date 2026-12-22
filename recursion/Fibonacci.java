package recursion;

public class Fibonacci {
  // it directly give the final no answer
  public static int calculate(int n){
    if(n==0 || n == 1){
      return n;
    }
    int fiboNo = calculate(n-1) + calculate(n-2);
    return fiboNo;
  }
  public static void main(String[] args) {
    System.out.println(calculate(5));
  }
}
