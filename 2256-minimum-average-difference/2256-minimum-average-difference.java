class Solution {
    public int minimumAverageDifference(int[] nums) {
        
       long sum = 0;

       for(int num : nums){
            sum += num;
       } 

       long ans = Integer.MAX_VALUE;
       int output = -1;

       long val = 0;

       for(int i = 1; i<=nums.length; i++){
            val += nums[i-1];
            long curr_sum = sum - val;

            long a = (long)(val/i);
            long b = 0;
            if(i != nums.length)
                b = (long)((curr_sum)/(nums.length - i));
            else{
                b = 0;
            }
            
            long res = (long)Math.abs(a - b);

            if(res < ans){
                ans = res;
                output = i-1;
            }

       }

       return output;

    }
}