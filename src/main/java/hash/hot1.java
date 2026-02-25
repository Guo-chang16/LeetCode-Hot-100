package hash;

import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class hot1 {

    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        if( nums==null || nums.length==0 || nums.length==1 ){
            return res;
        }
        HashMap<Integer,Integer> map=new HashMap(nums.length);

        for (int i = 0; i < nums.length; i++) {
            int s=target-nums[i];

            if(map.containsKey(s)){
                res[0]=i;
                res[1]=map.get(s);
                break;
            }
            map.put(nums[i],i);
        }
        return res;
    }
}
