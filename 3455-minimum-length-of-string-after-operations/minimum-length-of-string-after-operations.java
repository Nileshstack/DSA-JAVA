class Solution {
    public int minimumLength(String s) {
       int arr[]= new int[26];
       for(int i=0;i<s.length();i++){
        arr[s.charAt(i)-'a']++;
       } 
       int c=0;
       for(int i=0;i<arr.length;i++){
        if(arr[i]>0){
            if(arr[i]%2==0){
                c+=2;
            }else{
                c+=1;
            }
        }
       }
       return c;
    }
}