class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int high = 0;
        for(int num : nums){
            high = Math.max(num, high);
        }
        int ans = Integer.MAX_VALUE;
        int low=1;
        while(low<=high){
            int sum = 0;
            int mid = low + (high - low) / 2;
            for(int j=0; j<nums.length; j++){
                int div = (nums[j] + mid - 1) / mid;
                sum += div;
                if(sum>threshold) break;
            }
            if(sum <= threshold){
                ans = Math.min(ans, mid);
                high = mid-1;
            } else{
                low = mid+1;
            }
        }
        return ans;
    }
}