package recursion.Advance.PracticeQuestion;

public class DigitToString {
  public static void solution(String str,int n){
    if(str.length() == n){
      return;
    }
    char ch = str.charAt(n);
    switch (ch) {
      case '1':
        System.out.print(" One");
        break;
      case '2':
        System.out.print(" Two");
        break;
      case '3':
        System.out.print(" Three");
        break;
      case '4':
        System.out.print(" Four");
        break;
      case '5':
        System.out.print(" Five");
        break;
      case '6':
        System.out.print(" Six");
        break;
      case '7':
        System.out.print(" Seven");
        break;
      case '8':
        System.out.print(" Eight");
        break;
      case '9':
        System.out.print(" Nine");
        break;
      case '0':
        System.out.print(" Zero");
        break;
      default:
        break;
    }
    solution(str, n+1);
  }
  public static void main(String[] args) {
    String str ="1234";
    solution(str, 0);
  }
}
