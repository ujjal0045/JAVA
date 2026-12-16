package PracticeQuestion;

import java.util.Scanner;

public class lcm {
  public static void brute(int n,int m){
    int min = n < m ? n : m;
    int max = n > m ? n : m;
    for(int i =1; i<= min;i++){
      int mul = max * i;
      if(mul%n == 0 && mul%m == 0){
        System.out.println("Lcm:" + mul);
        break;
      }
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n1 = sc.nextInt();
    int n2 = sc.nextInt();
    brute(n1, n2);
    sc.close();
  }
}
