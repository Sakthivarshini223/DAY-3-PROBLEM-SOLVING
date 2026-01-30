public class panGram{
    public static void main(String args[]){
        String str="The quick brown fox jumps over the lazy dog";
        str=str.toLowerCase();
        boolean[] mark=new boolean[26];
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)>='a'&& str.charAt(i)<='z'){
                mark[str.charAt(i)-'a']=true;
            }
        }
        
        for(boolean b:mark){
            if(!b){
             System.out.print("Not a Pangram");
             return;
            }
        }
        System.out.print("Is a Pangram");
    }
}