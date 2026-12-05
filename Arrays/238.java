class Solution {
    public int[] productExceptSelf(int[] nums) {

       int n = nums.length;
        int[] arr = new int[n];
       int product = 1;

        for(int i =0; i<n; i++){

            arr[i] = product;
            product = product * nums[i];

        }
        int suffix =1;
            
            for(int k = n-1; k>=0; k--){
            arr[k] = arr[k] * suffix;
            suffix = suffix * nums[k];

        } 
        return arr;
           
    }
}
