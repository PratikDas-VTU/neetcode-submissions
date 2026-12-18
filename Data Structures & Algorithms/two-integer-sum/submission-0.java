class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i = 0;
        int j = 1;
        while(j<nums.length){
            if((nums[i] + nums[j]) == target){
                return new int[] {i,j};
            }if(j == nums.length - 1){
                i++;
                j = i+1;
                continue;
            }
            j++;
        }
        return new int[] {-1,-1};
    }
}
