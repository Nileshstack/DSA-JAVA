class Solution {
    public int countPalindromicSubsequence(String s) {
        int n= s.length();
        Set<Character> ss= new HashSet<>();
        for(int i=0;i<n;i++){
            ss.add(s.charAt(i));
        }
        int res=0;
        for(char letter : ss){
            int left_indx=-1;
            int right_indx=-1;
            for(int i=0;i<n;i++){
                if(s.charAt(i)==letter){
                    if(left_indx==-1){
                        left_indx=i;
                    }
                   right_indx=i;
                }
            }
            Set<Character> unique= new HashSet<>();
            for(int j= left_indx+1; j<right_indx;j++){
                unique.add(s.charAt(j));
            }
            res=res+unique.size();
        }
        return res;
    }
}