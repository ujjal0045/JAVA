package recursion.Advance.PracticeQuestion;

public class TowerOfHanoi {
  public static void solution(int n,String src,String helper,String dest){
    if(n == 1){
      System.out.println("tranfer disk: " + n + " from " + src + " to " + dest);
      return;
    }
    solution(n-1, src, dest, helper);
    System.out.println("tranfer disk: " + n + " from " + src + " to " + dest);
    solution(n-1, helper, src, dest);
  }
  public static void main(String[] args) {
    int n=3;
    solution(n, "s", "h", "d");
  }
}
