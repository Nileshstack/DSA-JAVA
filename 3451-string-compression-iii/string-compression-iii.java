class Solution {
    public String compressedString(String word) {
        int c=1;
        char w=word.charAt(0);
        StringBuilder sb = new StringBuilder("");
        for(int i=1;i<word.length();i++){
            char ch = word.charAt(i);
            if(ch==w && c<9){
                c++;
            }else{
                sb.append(Integer.toString(c));
                sb.append(word.charAt(i-1));
                
                w=ch;
                c=1;
            }
        }
        sb.append(Integer.toString(c));
         sb.append(word.charAt(word.length()-1));
        return sb.toString();
    }
}