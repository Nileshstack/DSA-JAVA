class Solution {
    public int numberOfBeams(String[] bank) {
        int prev =0;
        int res=0;
        for(int i=0;i<bank.length;i++){
            String s= bank[i];
            int curr=0;
            for(int j=0;j<s.length();j++){
                if(s.charAt(j)=='1'){
                    curr++;
                }
            }
          res+= (curr*prev);
          if(curr!=0){
            prev=curr;
          }
        }
        return res;
    }
}