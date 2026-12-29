class Solution {
    public boolean isPalindrome(int x) {
        int n=x;
        int rev=0,dig;
        while(x!=0)
        {
            rev=rev*10+x%10;
            x=x/10;
        }
        if(n<0)
        {
            return false;
        }
        else if(n==rev)
         return true;
        else
         return false;
    }

}