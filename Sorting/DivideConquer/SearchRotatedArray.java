package Sorting.DivideConquer;


public class SearchRotatedArray {
  // using divide & conqucer method
  public static int search(int arr[],int si,int ei,int target){
    // base condition
    if(si> ei ) return -1;


    int mid = si+(ei-si) / 2;

    // CASE FOUND 
    if(arr[mid] == target){
        return mid;
    }
    
    // mid on L1
    if(arr[si] <= arr[mid]){
      // case a: LEFT
      if(arr[si] <= target && target < arr[mid]){
        return search(arr, si, mid-1, target);
      } // case b: right
      else{
        return search(arr, mid+1, ei,target );
      }
    }
    // mid on L2
    else{
      // case c: right
      if(arr[mid] < target && target <= arr[ei]){
        return search(arr, mid+1, ei, target);
      } 
      // case d: left
      else{
        return search(arr, si, mid-1, target);
      }
    }
  }
  // solve with iteration
  public static int search1(int arr[],int target){
    int si=0;
    int ei = arr.length-1;

    while(si<=ei){
      int mid = si+ (ei-si) / 2;

      if(target == arr[mid]){
        return mid;
      }
      // L1 part
      if(arr[si] <= arr[mid]){
        // case a: left
        if(arr[si] <= target && target <= arr[mid]){
          ei = mid-1;
        } // case b: right
        else{
          si = mid+1;
        }
      }// L2 part
      else{
        // case c : right
        if(arr[mid] < target && target <= arr[ei]){
          si = mid +1;
        } // case d: left
        else{
          ei = mid -1;
        }
      }
    }
    return -1;
  }
  public static void main(String[] args) {
    int arr[] = {4,5,6,7,0,1,2};
    System.out.println("Search at: " + search(arr, 0, arr.length-1, 0));
    System.out.println("output: "+ search1(arr, 9));
  }
}
