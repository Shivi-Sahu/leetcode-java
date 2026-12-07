class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int count =1;
        int maxCount = 1;
        int n = nums.length;
        for(int i =1; i<n; i++){
            if(nums[i-1]<nums[i]){
                count++;
            }else{
                count =1;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
}
