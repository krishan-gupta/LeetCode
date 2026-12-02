class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i=0 , j=numbers.length -1  ;
        while(i<j){
            int[] result = {i+1,j+1};
            int sum = numbers[i] + numbers[j];
            if(sum==target){
                return result;
            }else if(sum>target){
                j--;
            }else if(sum<target){
                i++;
            }
        }
        return new int[]{-1,-1};
    }
}