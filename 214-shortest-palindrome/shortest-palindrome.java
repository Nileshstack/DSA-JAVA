class Solution {
    public String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        int l = s.length();
        if(s.equals(rev)){
            return rev;
        }
       int indx=0;
        for(int i=0;i<l;i++){
        if(s.substring(0,l-i).equals(rev.substring(i))){
            indx=l-i;
            break;
        }
        }
        StringBuilder sb =  new StringBuilder("");
        String rev2= new StringBuilder(s.substring(indx,l)).reverse().toString();
        sb.append(rev2);
        sb.append(s);
        return sb.toString();
    }
}