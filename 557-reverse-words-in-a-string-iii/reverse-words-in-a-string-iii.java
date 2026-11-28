class Solution {
    public String reverse(String s){
        return new StringBuilder(s).reverse().toString();
    }
    public String reverseWords(String s) {
        String arr[] = s.split(" ");
        StringBuilder sb = new StringBuilder("");
        for(int i=0;i<arr.length;i++){
            String temp = reverse(arr[i]);
            sb.append(temp);
            if(i==arr.length-1){
                continue;
            }else{
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}