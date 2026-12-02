class Solution {
    public int minSteps(String s, String t) {
       HashMap<Character,Integer> m1= new HashMap<>();  
       HashMap<Character,Integer> m2= new HashMap<>(); 
       for(int i=0;i<s.length();i++){
        char ch = s.charAt(i);
        char ch1=t.charAt(i);
        m1.put(ch, m1.getOrDefault(ch, 0) + 1);
        m2.put(ch1, m2.getOrDefault(ch1, 0) + 1);
       }
       int ans =0;
      for(char key : m1.keySet()){
        if(!m2.containsKey(key)){
            ans=ans+(m1.get(key));
        }else{
            if(m1.get(key)>m2.get(key)){
                ans+=m1.get(key)-m2.get(key);
            }
        }
      }
      return ans;
    }
}