class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int low = 0;
        int maxcnt = 0;
        int res = 0;

        for (int high = 0; high < n; high++) {
            freq[s.charAt(high) - 'A']++;
            maxcnt = Math.max(maxcnt, freq[s.charAt(high) - 'A']);

            int len = high - low + 1;
            int diff = len - maxcnt;

            if (diff > k) {
                freq[s.charAt(low) - 'A']--;
                low++;
            }

            len = high - low + 1;
            res = Math.max(res, len);
        }

        return res;
    }
}