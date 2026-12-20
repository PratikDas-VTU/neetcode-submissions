class Solution {
    public int removeElement(int[] nums, int val) {
        int count= 0;
        int [] expectedNums = new int[nums.length];
        int j = 0 ;
        for(int i = 0;i < nums.length;i++){
            if(nums[i] != val){
                expectedNums[j] = nums[i];
                j++;
                count++;
            }
        }
        for(int i = 0 ;i<count;i++){
            nums[i] = expectedNums[i];
        }
        return count;
    }
}