
public class Fibonacci {
  public static void printNo(int n) {
    Scanner sc = new Scanner(System.in);
    n = sc.nextInt();
    int a =1;
    int b = 1;
    int c ;
    System.out.print(a + " " + b + " ");
    while(n>0){
      c = a + b;
      b = a;
      System.out.print(c + " ");
      a = b;
      b = c;
      n--;
    }
  }
}