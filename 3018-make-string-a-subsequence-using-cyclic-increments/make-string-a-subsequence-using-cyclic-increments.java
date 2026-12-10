class Solution {
    public boolean canMakeSubsequence(String s1, String s2) {
       int i=0;
       int j=0;
       while(i<s1.length() && j<s2.length()){
        int ch1 = s1.charAt(i);
        int ch2 = s2.charAt(j);
        if(ch1==ch2 || (ch1 == 'z' ? 'a' : ch1 + 1) == ch2){
            j++;
        }
        i++;
       } 
       return s2.length()==j;
    }
}