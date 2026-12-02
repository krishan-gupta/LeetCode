class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0 , j=1 ;
        int n = nums.length ;
        int unique = 1;
        while(j<n){
            if(nums[j]==nums[j-1]){
                j++;
                continue;
            }else{
                i++;
                nums[i]=nums[j];
                unique++;
                j++;
            }
        }

        return unique;
    }
}