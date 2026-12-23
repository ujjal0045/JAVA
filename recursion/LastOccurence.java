package recursion;

public class LastOccurence {
  
  public static int lastOccurence(int arr[],int idx,int key){
    if(arr.length == idx){
      return -1;
    }
    int isFound = lastOccurence(arr, idx+1, key);

    if(isFound == -1 && arr[idx] == key){
      return idx;
    }
    return isFound;
  }
  public static void main(String[] args) {
    int arr[] = {2,4,6,2,14,5};
    int key = 2;
    System.out.println("Last occurence: "+lastOccurence(arr,0, key));
  }
}
