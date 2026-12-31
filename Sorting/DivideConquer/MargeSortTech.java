package Sorting.DivideConquer;

public class MargeSortTech {
  public static void mergeSort(int arr[],int si,int ei){
    if(si>=ei) return;

    int mid = si + (ei-si) / 2;
    mergeSort(arr, si, mid); // left part
    mergeSort(arr, mid+1, ei); // right part

    marge(arr, si, mid, ei);
  }

  public static void marge(int arr[],int si,int mid,int ei) {
    int temp[] = new int[ei-si+1];
    int i = si;
    int j = mid +1;
    int k =0;

    while(i <= mid && j <= ei){
      if(arr[i] < arr[j]){
        temp[k++] = arr[i++];
      } else{
        temp[k++] = arr[j++];
      }
    }

    // left part
    while(i <= mid){
      temp[k++] = arr[i++];
    }
    // right part
    while (j <= ei) {
      temp[k++] = arr[j++];
    }

    for(int a=0;a<temp.length;a++){
      arr[si+a] = temp[a];
    }

  }

  public static void printArr(int arr[]){
    for (int val : arr) {
      System.out.print(val + " ");
    }
  }
  public static void main(String[] args) {
    int arr[] = {6,2,9,5,3,8};
    mergeSort(arr, 0, arr.length-1);
    printArr(arr);
  }
}
