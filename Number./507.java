class Solution {
    public boolean checkPerfectNumber(int num) {
        int n = num;
        int sum =0;
        ArrayList<Integer> list = new ArrayList<>();
        for(int i =1; i< n; i++){
            if(n % i == 0){
                list.add(i);
                sum =  sum +i;
                

            }
             
        }
        return sum == n;
    }
}
