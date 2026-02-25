package array;

import java.util.Arrays;

public class hot188 {
    public static void rotate(int[] nums, int k) {
        int[] num = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int index = (i + k) % nums.length;
            num[index] = nums[i];
        }
        System.arraycopy(num,0,nums,0,nums.length);
    }
}
