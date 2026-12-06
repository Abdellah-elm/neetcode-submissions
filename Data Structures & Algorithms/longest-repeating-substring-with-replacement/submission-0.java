class Solution {
    public int characterReplacement(String s, int k) {

        int m = 0;

        for (char c = 'A'; c <= 'Z'; c++) {

            int l = 0;
            int modif = 0;

            for (int r = 0; r < s.length(); r++) {

                if (s.charAt(r) != c)
                    modif++;

                while (modif > k) {

                    if (s.charAt(l) != c)
                        modif--;

                    l++;
                }

                int max = r - l + 1;

                if (max > m)
                    m = max;
            }
        }

        return m;
    }
}