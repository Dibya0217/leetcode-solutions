class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int sum = 0, max = 0;
        int n = weights.length;
        for(int i = 0; i < n; i++) {
            sum += weights[i];
            if(max < weights[i]) max = weights[i];
        }

        int low = max, high = sum, ans = 0;

        while(low <= high) {
            int mid = (low + high)/2;

            if(findMaxDays(mid, weights, n, days)) {
                ans = mid;
                high = mid - 1;
            } else low = mid + 1;
        }
        return ans;
    }

    public boolean findMaxDays(int shipSize, int [] arr, int n, int days) {
        int currSize = 0, d = 1;

        for(int i = 0;i < n; i++) {
            if(currSize + arr[i] <= shipSize) currSize += arr[i];
            else {
                d++;
                currSize = arr[i];
            }
        }
        return d <= days;

    }
}