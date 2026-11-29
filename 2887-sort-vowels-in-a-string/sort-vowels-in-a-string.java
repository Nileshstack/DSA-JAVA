class Solution {
    public boolean isVovel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
            return true;
        }
        return false;
    }
    
    public String sortVowels(String s) {
        StringBuilder sb = new StringBuilder("");
        ArrayList<Character> list = new ArrayList<>();
        for(int i=0;i< s.length();i++){
            char ch = s.charAt(i);
            if(isVovel(ch)){
                list.add(ch);
            }
        }
        Collections.sort(list);
        int p=0;
        for(int i=0;i<s.length();i++){
            char ch2 = s.charAt(i);
            if(isVovel(ch2)){
                sb.append(list.get(p));
                p++;
            }else{
                sb.append(ch2);
            }
        }
        return sb.toString();
    }
}