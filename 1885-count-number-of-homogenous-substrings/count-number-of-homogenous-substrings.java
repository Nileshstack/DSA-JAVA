class Solution {
    public int countHomogenous(String st) {
     long mod = 1_000_000_007;
       long l =1;
       long s=1;
       for(int i=1;i<st.length();i++){
            if(st.charAt(i)==st.charAt(i-1)){
                l++;
            }else{
                l=1;
            }
            s=(l+s)%mod;
       } 
       return (int)s;
    }
}