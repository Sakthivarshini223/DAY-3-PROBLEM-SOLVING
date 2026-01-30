import java.util.*;
public class productTwo{
    public static void main(String[] args){
        int[] nums={1,2,3,4};
        int i=1;
        int[] left=new int[nums.length];
        int[] right=new int[nums.length];
        left[0]=1;
        right[nums.length-1]=1;
        int j=nums.length-1;
        while(i<nums.length){
         left[i]=nums[i-1]*left[i-1];
         i++;
        if(j>0){
        right[j-1]=nums[j]*right[j];
        j--;
        }
        }
       for(int k=0;k<nums.length;k++){
        nums[k]=left[k]*right[k];
       }
       System.out.print(Arrays.toString(nums));
    }
}