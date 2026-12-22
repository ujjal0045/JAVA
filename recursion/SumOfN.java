package recursion;

public class SumOfN {
  public static int calculate(int n){
    if(n == 1){
      return 1;
    }
    int sum = n + calculate(n-1);
    return sum;
  }
  public static void main(String[] args) {
    int n = 5;
    System.out.println("sum of n: "+calculate(n));
  }
}
