package recursion.Advance.PracticeQuestion;

public class ContiguousSubstring {
  public static void solution(String str,int st,int end, StringBuilder ans,int count){
        if(st == str.length()) {
            System.out.println(ans.toString().trim());
            System.out.println("Total contiguous Substring: " + count);
            return ;
        }
        if(end == str.length()){
            solution(str,st+1,st+1,ans,count);
            return ;
        }
        if(str.charAt(st) == str.charAt(end)){
            ans.append(str.substring(st,end+1)).append(" ");
            count++;
        }
        solution(str, st, end + 1, ans,count);
    }
    public static void main(String[] args) {
        String str = "abcab";
        solution(str,0,0,new StringBuilder(),0);
        solution("aba",0,0,new StringBuilder(),0);
    }
}
