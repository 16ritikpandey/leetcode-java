import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(candidates, 0, target, new ArrayList<>(), ans);
        return ans;
    }

    private void solve(int[] arr, int i, int target, List<Integer> list, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if (target < 0 || i == arr.length) {
            return;
        }

        list.add(arr[i]);
        solve(arr, i, target - arr[i], list, ans);
        list.remove(list.size() - 1);

        solve(arr, i + 1, target, list, ans);
    }
}
