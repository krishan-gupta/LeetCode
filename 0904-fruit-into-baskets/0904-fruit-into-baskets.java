class Solution {
    public int totalFruit(int[] fruits) {
        int low = 0 ; 
        int res = -1 ;
        Map<Integer , Integer> freq = new HashMap<>();
        int n = fruits.length;

        for(int high = 0 ; high < n ; high++){
            int num = fruits[high];
            freq.put(num , freq.getOrDefault(num , 0)+1);
        
            while(freq.size()>2){
                int leftnum = fruits[low];
                freq.put(leftnum , freq.get(leftnum)-1);

                if(freq.get(leftnum)==0){
                    freq.remove(leftnum);
                }

                low++;
            }

            int len = high-low+1;
            res = Math.max(res , len);

        }
        return res;
    }
}