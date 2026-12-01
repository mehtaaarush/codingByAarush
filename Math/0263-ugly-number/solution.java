class Solution {
    public boolean isUgly(int n) {
        if(n <= 0){
            return false;
        }
       int[] allowed = {2 , 3 , 5};

       for(int number : allowed){
           while(n % number == 0){
                n = n / number;
           }
       }
       return n == 1;
    }
}