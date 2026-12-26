package recursion.Advance;

public class TilingProblem {
  public static int solution(int n){
    if(n==0 || n == 1){
      return 1;
    }
     return solution(n-1) + solution(n-2);
  }
  public static void main(String[] args) {
    int n = 3;
    System.out.println("TOtal ways: " + solution(n));
    System.out.println("TOtal ways: " + solution(4));
  }
}
