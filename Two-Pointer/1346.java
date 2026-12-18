class Solution {
    public boolean checkIfExist(int[] arr) {
        Arrays.sort(arr);
        int i =0; 
        int j =0;

       while(i < arr.length && j <arr.length){
        if(i!= j && arr[i] ==  2* arr[j]){
            return true;
        }
        if(arr[i] < 2 * arr[j] ){
            i++; 
        } else{
            j++;
        }
        }
        return false;
       
      

        
    }
}
