class Solution {
    public int lengthOfLongestSubstring(String s) {
        int low = 0 ;
        int res = 0 ;
        Map<Character , Integer> freq = new HashMap<>();
        int n = s.length();


        for(int high=0 ; high< n ; high++){
            char c = s.charAt(high);
            freq.put(c , freq.getOrDefault(c ,0)+1);

            while(freq.size() < high-low+1){
                char leftchar = s.charAt(low);
                freq.put(leftchar, freq.get(leftchar)-1);

                if(freq.get(leftchar)==0){
                    freq.remove(leftchar);
                }

                low++;
            }
            int len = high-low +1;
            res = Math.max(res , len);

        }

        return res;
    }
}