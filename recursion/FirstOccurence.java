package recursion;

public class FirstOccurence {
  public static int checkOccurence(int arr[],int idx,int key){
    if(arr.length == idx){
      return -1;
    }
    if(arr[idx] == key){
      return idx;
    }
    return checkOccurence(arr, idx+1, key);
  }
  public static void main(String[] args) {
    int arr[] = {8,3,6,9,5};
    int key = 5;
    System.out.println("Index: "+ checkOccurence(arr, 0, key));
  }
}
