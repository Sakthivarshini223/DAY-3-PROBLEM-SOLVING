// import java.util.*;
// public class twoSort{
//     public static void main(String args[]){
//         int[] a1={1,3,5,7,9};
//         int[] a2={2,4,6,8,10};
//         ArrayList<Integer> a3=new ArrayList<>();
//         int i=0,j=0;
//         while(i<a1.length&&j< a2.length){
//             if(a1[i]<a2[j]){
//                 a3.add(a1[i]);
//                 i++;
//             }
//             else{
//                 a3.add(a2[j]);
//                 j++;
//             }
//         }
//         System.out.print(Arrays.toString(a3.toArray()));
//     }
// }

import java.util.*;
public class twoSort{
    public static void main(String args[]){
        int[] a1={1,3,5,7,9};
        int[] a2={2,4,6,8,10};
        int i=a1.length-1;
        int j=a2.length-1;
        a1=Arrays.copyOf(a1,a1.length+a2.length);
        int n=a1.length-1;
    
        
        while(i!=0&&j!=0){
            if(a1[i]<a2[j]){
               a1[n]=a2[j];
               n--;
               j--;
            }
            else{
                a1[n]=a1[i];
                a1[i]=a2[j];
                n--;
                i--;
                j--;
                
            }
        }
        System.out.print(Arrays.toString(a1));
    }
}