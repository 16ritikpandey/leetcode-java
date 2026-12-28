import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        solve(candidates, 0, target, new ArrayList<>(), ans);
        return ans;
    }

    private void solve(int[] arr, int i, int target, List<Integer> list, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if (i == arr.length || arr[i] > target) {
            return;
        }

        list.add(arr[i]);
        solve(arr, i + 1, target - arr[i], list, ans);
        list.remove(list.size() - 1);

        int next = i + 1;
        while (next < arr.length && arr[next] == arr[i]) {
            next++;
        }
        solve(arr, next, target, list, ans);
    }
}
