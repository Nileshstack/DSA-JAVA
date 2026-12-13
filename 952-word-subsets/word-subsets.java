class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        List<String> ans = new ArrayList<>();
        int[] required = new int[26];

        for (String w : words2) {
            int[] freq = new int[26];

            for (char c : w.toCharArray()) {
                freq[c - 'a']++;
            }

            for (int i = 0; i < 26; i++) {
                required[i] = Math.max(required[i], freq[i]);
            }
        }
        for (String w : words1) {
            int[] freq = new int[26];

            for (char c : w.toCharArray()) {
                freq[c - 'a']++;
            }

            boolean valid = true;

            for (int i = 0; i < 26; i++) {
                if (freq[i] < required[i]) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                ans.add(w);
            }
        }
        return ans;
    }
}