import java.util.*;

class Solution {
    Map<String, Boolean> dp = new HashMap<>();

    public boolean isScramble(String s1, String s2) {

        if (s1.equals(s2)) return true;

        if (s1.length() != s2.length()) return false;

        String key = s1 + "#" + s2;

        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (!Arrays.equals(a, b)) {
            dp.put(key, false);
            return false;
        }

        int n = s1.length();

        for (int i = 1; i < n; i++) {

            
            if (isScramble(s1.substring(0, i),
                          s2.substring(0, i)) &&
                isScramble(s1.substring(i),
                          s2.substring(i))) {

                dp.put(key, true);
                return true;
            }

            
            if (isScramble(s1.substring(0, i),
                          s2.substring(n - i)) &&
                isScramble(s1.substring(i),
                          s2.substring(0, n - i))) {

                dp.put(key, true);
                return true;
            }
        }

        dp.put(key, false);
        return false;
    }
}