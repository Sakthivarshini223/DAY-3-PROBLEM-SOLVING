import java.util.*;
public class reverse{
    public static void main(String args[]){
        int[] arr={1,2,3,4,5,6,7,8,9};
        int n=arr.length/2;
        int i=0;
        for(int j=arr.length-1;j>=n;j--){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
        }
       
        System.out.print(Arrays.toString(arr));
    }
}