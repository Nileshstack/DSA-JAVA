class Solution {
    public long countSubstrings(String s, char c) {
        long f =0;
        for(int i=0;i<s.length();i++){
            if(c== s.charAt(i)){
                f++;
            }
        }
        long ans =0;
        for(long i=1;i<=f;i++){
            ans+=i;
        }
        return ans;
    }
}