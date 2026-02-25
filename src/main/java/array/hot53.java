package array;

public class hot53 {



    public int maxSubArray(int[] nums) {
            int maxValue=nums[0];
            int curValue=nums[0];


        for (int i = 1; i < nums.length; i++) {
            curValue=Math.max(nums[i],curValue+nums[i]);
            maxValue=Math.max(curValue,maxValue);
        }

return maxValue;


        }



}
