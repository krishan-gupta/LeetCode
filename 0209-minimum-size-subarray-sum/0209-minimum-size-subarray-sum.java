class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low = 0 ;
        int high = 0;
        int result = Integer.MAX_VALUE ;
        int sum = 0 ;
        int n = nums.length ;
        while(high<n){
            sum =  sum + nums[high];
            while(sum>=target){
                int length = high-low+1 ;
                result = Math.min(result , length);
                sum = sum - nums[low];
                low++;
            }
            high++;
        }

        if(result == Integer.MAX_VALUE){
            return 0 ;
        }else{
            return result;
        }
    }
}