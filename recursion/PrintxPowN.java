package recursion;

public class PrintxPowN {
  // TC -> O(N)
  public static int multiPow(int x,int n){
    if(n == 0){
      return 1;
    }
    int mul = x * multiPow(x, n-1);
    return mul;
  }
  // TC -> O(LogN)
  public static int multiPowOptimzed(int x,int n){
    if(n==0){
      return 1;
    }
    int halfpower= multiPowOptimzed(x, n/2);
    int halfPowerSq = halfpower * halfpower ;
    // n is odd
    if(n % 2 != 0){
      halfPowerSq = x*halfPowerSq;
    }
    return halfPowerSq;
  }
  public static void main(String[] args) {
    int x = 2;
    int n = 10;
    System.out.println(multiPow(x, n));
    System.out.println(multiPowOptimzed(x, n));
  }
}
