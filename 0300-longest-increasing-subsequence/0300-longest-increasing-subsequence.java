class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] tiles = new int[nums.length];
        int size = 0;

        for(int i = 0; i < nums.length; i++) {
            int low = 0, high = size;
            while(low < high) {
                int mid = (low + high)/2;
                if(tiles[mid] < nums[i]) low = mid + 1;
                else high = mid;
            }
            tiles[low] = nums[i];
            if(low == size) size++; 
        }
        return size;
    }
}