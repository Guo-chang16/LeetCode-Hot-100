package windows;

import java.util.HashSet;
import java.util.Set;

public class hot3 {


    public int lengthOfLongestSubstring(String s) {
        int left = 0; // 滑动窗口左边界
        int maxLen = 0; // 记录最大长度
        Set<Character> set = new HashSet<>(); // 存储当前窗口的无重复字符

        // 右指针遍历整个字符串，初始化为0（从第一个字符开始）
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // 关键：重复时连续移动左指针，直到移除重复字符
            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }
            // 加入当前字符，更新最大长度
            set.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}