package recursion;

public class DecreasingOrder {
  public static void IncreasingPrint(int n){
    if(n == 0){
      return;
    }
    IncreasingPrint(n-1);
    System.out.println(n + " ");
  }
  
  public static void printData(int n){
    
    if(n == 0){
      return;
    }
    System.out.println(n + " ");
    printData(n-1);
    
  }
  public static void main(String[] args) {
    int n = 10;
    IncreasingPrint(n);
  }
}
