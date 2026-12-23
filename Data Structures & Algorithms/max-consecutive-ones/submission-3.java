class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0;
        int j = 0;
        for(int num : nums){
            if(num != 1) {
                j =0;
                
            }
            else {
                j++;
                maxCount = Math.max(maxCount , j);
            }
            
        }
        return maxCount;
    }
}