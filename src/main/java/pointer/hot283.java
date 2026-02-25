package pointer;

public class hot283 {

    public void moveZeroes(int[] nums) {
        int nonZeroPos = 0;
        int temp;

        for (int i = 0; i < nums.length; i++) {
            if(nums[i]!=0){
                temp=nums[nonZeroPos];
                nums[nonZeroPos]=nums[i];
                nums[i]=temp;
                nonZeroPos++;
            }
        }
    }
}
