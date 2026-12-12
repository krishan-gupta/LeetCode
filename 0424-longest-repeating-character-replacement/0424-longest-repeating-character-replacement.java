class Solution {
    public int characterReplacement(String s, int k) {
        char[] arr = s.toCharArray();
        int[] freq = new int[26];
        int low = 0;
        int maxcnt = 0;

        for (int high = 0; high < arr.length; high++) {
            int idx = arr[high] - 'A';
            freq[idx]++;
            if (freq[idx] > maxcnt) {
                maxcnt = freq[idx];
            }

            if ((high - low + 1) - maxcnt > k) {
                freq[arr[low] - 'A']--;
                low++;
            }
        }

        return arr.length - low;
    }
}