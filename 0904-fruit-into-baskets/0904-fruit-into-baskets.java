class Solution {
    public int totalFruit(int[] fruits) {
        int fruit1 = -1, fruit2 = -1;
        int count1 = 0, count2 = 0;
        int currentWindow = 0, maxFruits = 0;

        for (int fruit : fruits) {
            if (fruit == fruit1 || fruit == fruit2) {
                currentWindow++;
            } else {
                currentWindow = count2 + 1;
            }

            if (fruit == fruit2) {
                count2++;
            } else {
                fruit1 = fruit2;
                count1 = count2;
                fruit2 = fruit;
                count2 = 1;
            }

            maxFruits = Math.max(maxFruits, currentWindow);
        }

        return maxFruits;
    }
}