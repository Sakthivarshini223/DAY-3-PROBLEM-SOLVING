import java.util.*;
public class product{
    public static void main(String args[]){
        int[] arr={1,2,3,4,0};
        int product=1;
        int count=0;
        int k=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                count++;
                k=i;
                continue;
            }
            product*=arr[i];
        }
        if(count==1){
                    Arrays.fill(arr,0);
                    arr[k]=product;
                    System.out.print(Arrays.toString(arr));
                    return;
            }
        
        if(count>1){
            Arrays.fill(arr,0);
            System.out.print(Arrays.toString(arr));
            return;
        }
        for(int i=0;i<arr.length;i++){
            arr[i]=product/arr[i];
        }
        System.out.print(Arrays.toString(arr));

    }
}