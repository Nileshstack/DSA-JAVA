class Solution {
    public String customSortString(String o, String s) {
        HashMap<Character,Integer> m= new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            m.put(ch,m.getOrDefault(ch,0)+1);
        }
        StringBuilder sb = new StringBuilder("");
        for(int i=0;i<o.length();i++){
            char ch = o.charAt(i);
            if(!m.containsKey(ch)){
                continue;
            }
            int freq= m.get(ch);
            while(freq>0){
                sb.append(ch);
                freq--;
            }
            m.put(ch,0);
        }
        for(char ch : m.keySet()){
            int freq= m.get(ch);
            if(freq>0){
                while(freq>0){
                    sb.append(ch);
                    freq--;
                }
            }
        }
        return sb.toString();
    }
}