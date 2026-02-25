package hash;

import java.util.*;

public class hot49 {


    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        List<List<String>> list=new ArrayList<>();

        for (String str : strs) {
            char [] array=str.toCharArray();
            Arrays.sort(array);
            String newStr=new String(array);

            if(map.containsKey(newStr)){
                map.get(newStr).add(str);
            }else{
                map.put(newStr, new ArrayList<>());
                map.get(newStr).add(str);
            }
        }
        return new ArrayList<>(map.values());
    }
}
