class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int minSpeed = 1;
        int maxSpeed = 0;

        for(int max : piles){
            maxSpeed = Math.max(max,maxSpeed);
        }

        // int left = 0;
        // int right = piles.length-1;

        while(minSpeed < maxSpeed){

        int mid = minSpeed + (maxSpeed - minSpeed) / 2;
        long hour_need = minHour(piles, mid);
            if(hour_need <= h){
                maxSpeed = mid;
            }else{
                minSpeed = mid+1;
            }
        }

        return minSpeed;
    }


    private long minHour(int[] piles , int speed){
        long updated_h = 0;
        for(int i : piles){
            updated_h += Math.ceil((double) i / speed);
        }
        return updated_h;
    }
}