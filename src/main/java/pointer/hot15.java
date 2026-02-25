package pointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class hot15 {

    public static void main(String[] args) {
        int [] num={-1,0,1,2,-1,-4};
        List<List<Integer>> lists = threeSum(num);

        for (List<Integer> list : lists) {
            System.out.println(list);
        }

    }


    public static List<List<Integer>> threeSum(int[] nums) {
    List<List<Integer>> res=new ArrayList<>();

        Arrays.sort(nums);

    if(nums[0]>0 || nums[nums.length-1]<0){
        return res;
    }

        for (int i = 0; i < nums.length; i++) {
            int left=i+1;
            int right= nums.length-1;

            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }

            while(left<right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum > 0) {
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left<right && nums[left]==nums[left+1]){left++;}
                    while (left<right && nums[right]==nums[right-1]){right--;}
                    left++;
                    right--;
                }
            }
        }
        return res;
    }
}
