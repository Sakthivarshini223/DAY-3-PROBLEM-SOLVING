public class maxProfit {
    static int maximumProfit(int[] prices) {
        int min=prices[0];
        int profit=0;
        int max=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<min)
            min=prices[i];

            else{
                profit=prices[i]-min;
                if(profit>max)
                max=profit;
            }
        }
        return max;
    }
    public static void main(String args[]){
        int[] prices={7,3,1,5,4};
        int n=maximumProfit(prices);
        System.out.print("maximumProfit is "+n);
    }
}