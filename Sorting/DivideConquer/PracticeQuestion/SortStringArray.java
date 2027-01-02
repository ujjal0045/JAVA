package Sorting.DivideConquer.PracticeQuestion;

public class SortStringArray {
  public static void margeSort(String str[],int si,int ei){
    // base condtion
    if(si>= ei) return;

    // kaam
    int mid = si+(ei-si)/2;
    margeSort(str, si, mid); // left call
    margeSort(str, mid+1, ei); // right call

    marge(str, si,mid, ei);
  }
  public static void marge(String str[],int si, int mid, int ei){
    String temp[] = new String[ei-si+1];
    int i = si;
    int j = mid+1;
    int k = 0;
    while(i<=mid && j <= ei){
      //if(str[i].charAt(0) < str[j].charAt(0))
      if(str[i].compareTo(str[j]) <= 0){
        temp[k++] = str[i++];
      } else{
        temp[k++] = str[j++];
      }
    }

    // left part
    while (i <= mid) {
      temp[k++] = str[i++];
    }
    // right part
    while (j<=ei) {
      temp[k++] = str[j++];
    }

    for(k=0;k<temp.length;k++){
      str[si+k] = temp[k];
    }
  }
  public static void main(String[] args) {
    String str[] = {"sun","earth","mars","mercury"};
    margeSort(str, 0, str.length-1);
    for (String s : str) {
      System.out.print(s + " ");
    }
  }
}
