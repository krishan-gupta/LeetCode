class Solution {
    public int find(int[] a) {
        int maxc = -1;
        for (int i = 0; i < 256; i++) {
            maxc = Math.max(maxc, a[i]);
        }
        return maxc;
    }

    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] freq = new int[256];
        int low = 0;
        int high = 0;
        int res = Integer.MIN_VALUE;

        for (high = 0; high < n; high++) {
            freq[s.charAt(high)]++;
            int len = high - low + 1;
            int maxcnt = find(freq);
            int diff = len - maxcnt;

            while (diff > k) {
                freq[s.charAt(low)]--;
                low++;
                maxcnt = find(freq);
                len = high - low + 1;
                diff = len - maxcnt;
            }

            len = high - low + 1;
            res = Math.max(res, len);
        }

        return res;
    }
}