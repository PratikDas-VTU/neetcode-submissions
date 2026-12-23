class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int j = 0;
        for(int num : nums){
            if(num != 1) j =0;
            else j++;

            if(j > max ){
                max = j;
            }
        }
        return max;
    }
}