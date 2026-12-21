class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = 0, n = piles.length, ans = 0;
        for(int i = 0; i < n; i++) {
            if(high < piles[i]) high = piles[i];
        }

        while(low <= high) {
            int mid = (low + high)/2;
            if(withinHours(mid, piles, n, h)) {
                ans = mid;
                high = mid - 1;
            } else low = mid + 1;
        }
        return ans;
    }

    public boolean withinHours(int speed, int [] arr, int n, int hours) {
        long totalHours = 0;

        for(int i = 0;i < n; i++) {
            totalHours += ((long)arr[i]+(speed-1))/speed;
        }
        return totalHours <= hours;
    }
}