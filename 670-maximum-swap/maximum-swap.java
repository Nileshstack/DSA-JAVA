class Solution {
    public String swap(String s, int s1, int s2){
        StringBuilder sb = new StringBuilder(s);
        char temp = sb.charAt(s1);
        sb.setCharAt(s1, sb.charAt(s2));
        sb.setCharAt(s2, temp);
        return sb.toString();
    }
    public int maximumSwap(int num) {
       String s = Integer.toString(num);
       int l = s.length();
       int max = num;
       for(int i=0;i<l;i++){
        for(int j=i+1;j<l;j++){
            String str = swap(s,i,j);
            int value= Integer.parseInt(str);
            max= Math.max(value,max);
        }
       }
       return max;
    }
}