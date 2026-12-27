package recursion.Advance;

public class BinaryStringProblem {
  public static void solution(int n,int lastSpace, String str){
    if(n == 0){
      System.out.println(str);
      return;
    }
    solution(n-1, 0, str+"0");
    if(lastSpace == 0){
      solution(n-1, 1, str+"1");
    }
  }
  public static void main(String[] args) {
    solution(3, 0, "");
    System.out.println("______________________________________________________");
    solution(3, 1, "");
  }
}
