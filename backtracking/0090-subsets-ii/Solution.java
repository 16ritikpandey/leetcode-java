import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums, 0, new ArrayList<>(), ans);
        return ans;
    }

    private void solve(int[] nums, int i, List<Integer> list, List<List<Integer>> ans) {
        if (i == nums.length) {
            ans.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[i]);
        solve(nums, i + 1, list, ans);
        list.remove(list.size() - 1);

        int next = i + 1;
        while (next < nums.length && nums[next] == nums[i]) {
            next++;
        }
        solve(nums, next, list, ans);
    }
}
