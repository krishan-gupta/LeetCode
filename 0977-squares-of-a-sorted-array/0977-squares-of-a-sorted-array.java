class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length ;
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for(int i=0 ; i<n ; i++){
            if(nums[i]>=0){
                pos.add(nums[i]);
            }else{
                neg.add(nums[i]);
            }
        }

        int lpos = pos.size();
        int lneg = neg.size() ;

        int[] res = new int[n];

        //Case 1
        if(lneg == 0){
            for(int i=0 ; i<lpos ; i++){
                res[i]= pos.get(i)*pos.get(i);
            }
        }
        
        //Case 2
        if(lpos == 0){
            for(int i=0 ; i<lneg ; i++){
                res[n-i-1]= neg.get(i)*neg.get(i);
            }
        }

        //Case 3
        //make two different arrays then compare and merge

        int p = 0;            
        int q = lneg - 1;    
        int k = 0;           

        // Compare squares from both lists and put the smaller one into res
        while (p < lpos && q >= 0) {
            int posSq = pos.get(p) * pos.get(p);
            int negSq = neg.get(q) * neg.get(q);

            if (posSq <= negSq) {
                res[k++] = posSq;
                p++;
            } else {
                res[k++] = negSq;
                q--;
            }
        }

        while (p < lpos) {
            res[k++] = pos.get(p) * pos.get(p);
            p++;
        }

        while (q >= 0) {
            res[k++] = neg.get(q) * neg.get(q);
            q--;
        }


        return res;
    }
}