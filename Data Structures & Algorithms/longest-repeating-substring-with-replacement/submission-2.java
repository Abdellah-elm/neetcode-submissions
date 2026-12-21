class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int n = s.length();
        int max2 = 0;
        int max = 0;
        int l = 0;

        for (int r = 0; r < n; r++) {
            char x = s.charAt(r);
            map.put(x, map.getOrDefault(x, 0) + 1);
            max = Math.max(max, map.get(x));

            while ((r - l + 1) - max > k) {
                char ll = s.charAt(l);
                int updated = map.get(ll) - 1;
                if (updated == 0) {
                    map.remove(ll);
                } else {
                    map.put(ll, updated);
                }
                l++;
            }

            max2 = Math.max(max2, r - l + 1);
        }

        return max2;
    }
}