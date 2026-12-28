import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int ans = 0;
        for (int x : set) {
            if (set.contains(x - 1)) continue;

            int len = 1;
            while (set.contains(x + len)) {
                len++;
            }
            ans = Math.max(ans, len);
        }
        return ans;
    }
}
