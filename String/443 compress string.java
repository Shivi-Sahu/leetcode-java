class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int i =0;
        int index =0;
        while(i<n) {
            char curr = chars[i];
            int count = 0;
            while(i< n && chars[i] == curr){
            i++;
            count++;
        }
            
            chars[index] = curr;
            index++;

            if(count >1){
                String str = String.valueOf(count);  //integer (int) ko String mein convert karna

                for(int j =0; j<str.length(); j++){
                    chars[index] = str.charAt(j);
                    index++;
                }
            }
        }
        return index;
    }
}
/*i aage badhta hai jab bhi inner loop mein matching character milta hai.



index tab badhta hai jab hum compressed array mein kuch write karte hain.



Jab i ko different character milta hai, inner loop rukta hai. Phir us group ka character aur count write hota hai.*/
