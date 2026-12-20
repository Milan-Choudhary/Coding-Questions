class Solution {
    public long subArrayRanges(int[] nums) {
        
        
        long ans = 0;

        for(int i = 0; i<nums.length; i++){
            int max_num = nums[i];
            int min_num = nums[i];
            for(int j = i+1; j<nums.length; j++){
                max_num = Math.max(max_num,nums[j]);
                min_num = Math.min(min_num,nums[j]);
                ans += max_num - min_num;
            }
        }

        return ans;

    }
}