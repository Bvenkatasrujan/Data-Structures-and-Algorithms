class Solution {
    public int reverse(int x) {
        String s=String.valueOf(x);
        boolean negative=s.charAt(0)=='-';
        if(negative)
        {
            s=s.substring(1);
        }
        StringBuilder sb=new StringBuilder(s);
        sb.reverse();
        try
        {
            int result=Integer.parseInt(sb.toString());
            return negative?-result:result;
        }
        catch(NumberFormatException e)
        {
            return 0;
        }
    }
}