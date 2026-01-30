public class stringPalindrome{
    public static void main(String args[]){
        String str="mother";
        int l=0;
        int r=str.length()-1;
        while(l<r){
            if(str.charAt(l)!=str.charAt(r)){
                System.out.println("Not a palindrome");
                return;
            }
            l++;
            r--;
        }
        System.out.println("Is a palindrome");
    }
}