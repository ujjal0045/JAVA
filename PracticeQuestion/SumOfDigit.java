package PracticeQuestion;

public class SumOfDigit {
  static int sumNo(int n){
    int sum = 0;
    while(n>0){
      int rem = n % 10;
      sum += rem;
      n /= 10; 
    }
    return sum;
  }
  public static void main(String[] args) {
    System.out.println("Sum of the digit: " + sumNo(234));


  }
}
