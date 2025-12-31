// Check Palindrome Number.

class Solution {
    public boolean isPalindrome(int n) {
        int orig = n;
        int sum = 0;
        while(n>0){
            int ld = n%10;
            sum = (sum * 10) + ld;
            n = n/10;


        }
        if(sum == orig){
            return true;
        }
        else {
            return false;
        }
        
    }
}
