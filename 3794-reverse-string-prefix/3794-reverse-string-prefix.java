class Solution {
    public String reversePrefix(String s, int k) {
        char c[]=s.toCharArray();
        for(int i=0;i<k/2;i++)
        {
            char temp=c[i];
            c[i]=c[k-1-i];
            c[k-1-i]=temp;
        }
        return new String(c);
    }
}