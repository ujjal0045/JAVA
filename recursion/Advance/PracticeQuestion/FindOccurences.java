package recursion.Advance.PracticeQuestion;

import java.util.HashSet;

public class FindOccurences {
  public static void solution(int arr[],int idx,int key,HashSet <Integer> set ){
    if(idx == arr.length){
      System.out.println(set);
      return;
    }
    if(arr[idx] == key){
      set.add(idx);
    }
    solution(arr, idx+1, key, set);
  }
  public static void main(String[] args) {
    int arr[] = {3,2,4,5,6,2,7,2,2};
    int key=2;
    solution(arr, 0, key, new HashSet<>());
  }
}
