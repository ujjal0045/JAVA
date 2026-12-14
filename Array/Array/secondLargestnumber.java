package Array;
public class secondLargestnumber {
  public static void main(String[] args) {
    int arr[] = {10,4,19,20};
    int max1 = arr[0],max2 = Integer.MIN_VALUE;
    for(int i=1;i<arr.length;i++){
      if(max2 < arr[i] ){
        max2=arr[i];
      }
      if(max1 < max2){
        int temp = max1;
        max1 = max2;
        max2 = temp;
      }
    }
    System.out.println("First largest: " + max1);
    System.out.println("Second largest: " + max2);
  }
}
