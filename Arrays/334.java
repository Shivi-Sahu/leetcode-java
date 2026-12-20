class Solution {
    public boolean increasingTriplet(int[] nums) {
        int n = nums.length;
        int first  = Integer.MAX_VALUE;
        int secound = Integer.MAX_VALUE;
        for(int num : nums ){
            if(num <= first){
                first = num;
                
            }
            else  if(num<= secound){
                secound = num;
            }
            else{
                return true;
            }
        }
        return false;
     }
}
