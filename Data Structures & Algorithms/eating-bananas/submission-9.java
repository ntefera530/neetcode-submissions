class Solution {
    public int minEatingSpeed(int[] piles, int h) {


        int max_pile = -1;
        int bph = -1;

        for(int i = 0; i < piles.length; i++){
            max_pile = Math.max(max_pile, piles[i]);
        }

        int low = 1; 
        int high = max_pile;

        while(low <= high){
            int mid = low + (high - low) / 2;

            // if it takes 10, but 9 = max, we need to increase how many we eat per hour
            if(eat(piles, mid) > h){
                low = mid + 1;
            }
            else if(eat(piles, mid) <= h){
                bph = mid;
                high = mid - 1;
            }
        }



        return bph;
    }

    public long eat(int[] piles, int eat_rate){
        long hours = 0;
        for(long x : piles){
            hours += Math.ceilDiv(x, eat_rate);
        }

        return hours;
        
    }
}
