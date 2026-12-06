
class Solution {
    public boolean solve(String s1, String s2) {

        String arr1[] = s1.split(" ");
        String arr2[] = s2.split(" ");

        int n = arr1.length;
        int m = arr2.length;
        int i = 0;

        while (i < m && arr1[i].equals(arr2[i])) {
            i++;
        }
        int j = 0;

        while (j < m - i &&
               arr1[n - 1 - j].equals(arr2[m - 1 - j])) {
            j++;
        }

        return i + j == m;
    }

    public boolean areSentencesSimilar(String s1, String s2) {

        if (s1.length() >= s2.length()) {
            return solve(s1, s2);
        } else {
            return solve(s2, s1);
        }
    }
}
