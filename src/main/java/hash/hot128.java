package hash;

import java.util.HashSet;

public class hot128 {

    public int longestConsecutive(int[] nums) {

        if(nums.length==0 || nums.length==1){
            return nums.length;
        }

        int maxLength=0;

        HashSet<Integer> set=new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (Integer i : set) {
            if(!set.contains(i-1)){
                int currLength=1;
                int currNum=i;

            while(!set.contains(i+1)){
                currNum++;
                currLength++;
                }
            maxLength=Math.max(maxLength,currLength);
            }
        }
        return maxLength;
    }


}
