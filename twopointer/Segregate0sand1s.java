import java.util.Arrays;
class Solution {
    void segregate0and1(int[] arr) {
     int i=0;
     int j= arr.length-1;
     while(i<j){
         if(arr[i]==0 && arr[j]==1){
             i++;
             j--;
         }
         else if(arr[i]==0 && arr[j]==0){
             i++;
         }else if(arr[i]==1 && arr[j]==1){
             j--;
         }else{
             int temp= arr[i];
             arr[i]=arr[j];
             arr[j]=temp;
         }
     }
        
    }
    public static void main(String[] args) {
        Solution obj = new Solution();
 
        int[] arr = {0, 1, 0, 1, 0, 0, 1, 1, 1, 0};
 
        obj.segregate0and1(arr);
System.out.println(Arrays.toString(arr));
    }
}
