class Solution {
    public List<Integer> pancakeSort(int[] arr) {
        
        List<Integer> ans = new ArrayList<>();
    
        for(int end = arr.length-1; end>0 ; end--){

            int maxelement = arr[0] ;
            int maxIndex =0;

            for(int i =0 ;i<= end; i++){
               if( arr[i] > maxelement){
                maxelement = arr[i];
               maxIndex =i;
               }
            }

           
         if(maxIndex != end){
               if(maxIndex > 0) {
                  flip(arr, maxIndex + 1);
                   ans.add(maxIndex + 1);
                }
               
                  flip(arr, end + 1);
                   ans.add(end + 1);
             }  
        }

                   return ans;
        
    }
    public void flip (int[]arr,int k){
        int left =0;
        int right = k-1;
        while(left<right){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
        }
        
    }
              
}
