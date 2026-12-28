package recursion.Advance.PracticeQuestion;

public class CountStringLength {
  public static int solution(String str,int idx){
    if(str==null || str.length() == idx) return 0;

    return 1+solution(str, idx+1);
  }
  public static void main(String[] args) {
    String str ="dsjfajgj";
    System.out.println("Length: " + solution(str, 0));
  }
}
