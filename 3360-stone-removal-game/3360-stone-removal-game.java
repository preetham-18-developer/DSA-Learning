class Solution {
    public boolean canAliceWin(int n) {
        
       int count = 0;
       int prev = 10;

       while(n - count >= 0){

        count++;
        n = n - prev + count;
       }
            if(count % 2 != 0) return false;

            return true;
       }
    }
