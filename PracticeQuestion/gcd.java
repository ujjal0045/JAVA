package PracticeQuestion;

import java.util.*;

public class gcd{
  public static int returnGcd(int n,int m){
    int min = n < m ? n : m;
    int ans=0;
    for(int i = 1;i<=min;i++){
      if(n%i == 0 && m % i == 0){
        ans = i;
      }
    }
    return ans;
  }
  public static void optimalApp(int n,int m){
    while (m > 0) {
      int rem = n % m;
      n = m;
      m = rem;
    }
    System.out.println("2nd approach: " + n);
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n1 = sc.nextInt();
    int n2 = sc.nextInt();
    System.out.println("GCD : " + returnGcd(n1, n2));
    optimalApp(n1, n2);
    sc.close();
  }
}
