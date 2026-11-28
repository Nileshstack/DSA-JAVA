class Solution {
    public String check(String s){
        int l = s.length();
        StringBuilder sb = new StringBuilder("");
        for(int i=0;i<l;i++){
            char ch = s.charAt(i);
            if(ch=='#'){
                if(sb.length()>0){
                sb.deleteCharAt(sb.length()-1);
                }
            }else{
                sb.append(ch);
            }

        }
        return sb.toString();
    }
    public boolean backspaceCompare(String s, String t) {
        String s1= check(s);
        String s2= check(t);
        if(s1.equals(s2)){
            return true;
        }
        return false;
    }
}