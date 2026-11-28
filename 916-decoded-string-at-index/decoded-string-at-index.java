class Solution {
    public String decodeAtIndex(String s, int k) {
        int l= s.length();
        long  size =0;
        for(int i=0;i<l;i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                size*= (ch-'0');
            }else{
                size++;
            }
        }
        for(int i=l-1;i>=0;i--){
             k%= size;
             if(k==0 && Character.isLetter(s.charAt(i))){
                return "" + s.charAt(i);
             }
             if(Character.isLetter(s.charAt(i))){
                size--;
             }else{
                size/=(s.charAt(i)-'0');
             }
        }
        return "";
    }
}