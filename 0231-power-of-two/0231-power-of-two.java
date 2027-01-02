class Solution {
    public boolean isPowerOfTwo(int n) {
     return true ? ((n&(n-1))==0 && n>0) : false;
    }
}