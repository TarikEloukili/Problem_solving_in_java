public class profitMaximisation {
    public static int calculerProfitMaxx(int[] prix){
        if (prix==null || prix.length<2) return 0;

        int minPrix = prix[0];
        int maxProfit= 0;

        for (int i=1; i<prix.length; i++){
            int profit = prix[i]-minPrix;
            maxProfit= Math.max(maxProfit, profit);
            minPrix = Math.min(minPrix, prix[i]);
        }
        return maxProfit;
    }

    public static void main(String[] args){
        int[] prix = {310, 315, 275, 295, 260, 270, 290, 230, 255, 250};
        System.out.println("Profit maximale est :" + calculerProfitMaxx(prix));
    }
}

// complexite temporelle: O(n)
// complexite spatiale: O(1)


