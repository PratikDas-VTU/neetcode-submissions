class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int [] ans = new int[2*n];
        
        int j = 0;
        for(int i = 0;i<2*n;i++){

            ans[i] = nums[j];
            if(j == n-1){
                j = 0;
            }else{
                j++;
            }
        }
        return ans;
    }
}