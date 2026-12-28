import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(1, k, n, new ArrayList<>(), ans);
        return ans;
    }

    private void solve(int num, int k, int n, List<Integer> list, List<List<Integer>> ans) {
        if (list.size() == k) {
            if (n == 0) ans.add(new ArrayList<>(list));
            return;
        }
        if (num > 9 || num > n) return;

        list.add(num);
        solve(num + 1, k, n - num, list, ans);
        list.remove(list.size() - 1);

        solve(num + 1, k, n, list, ans);
    }
}
