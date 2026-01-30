public class longestSub{
    public static void main(String args[]){
        int[] a={1,4,8,200,108,39,49,2};
        int count=1;
        int c=0;
        for(int i=0;i<a.length-1;i++){
           
            if(a[i]+1==a[i+1]){
               count++;
            }
            else{
                c=Math.max(c,count);
                count=1;
            }
            c=Math.max(c,count);
               
        
        }
        if(c>1){
            System.out.print("-1");
        }
        System.out.print(c);
    }
}