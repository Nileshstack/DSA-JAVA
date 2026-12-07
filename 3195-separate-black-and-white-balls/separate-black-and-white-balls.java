class Solution {
    public long minimumSteps(String s) {
        long swap = 0;
        long once = 0;
        for(int i=0;i<s.length();i++){
           if(s.charAt(i)=='1'){
            once++;
           }   else{
            swap+=once;
           }
        }
        return swap;
    }
}