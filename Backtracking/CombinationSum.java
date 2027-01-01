package Backtracking;
import java.util.*;
class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        solve(candidates, target, 0, new ArrayList<>());

        return ans;
    }

    void solve(int[] arr, int target, int index, List<Integer> temp) {

        // Target achieved
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Try all available candidates
        for (int i = index; i < arr.length; i++) {

            if (arr[i] <= target) {

                // Choose
                temp.add(arr[i]);

                // Explore (same index because reuse is allowed)
                solve(arr, target - arr[i], i, temp);

                // Backtrack
                temp.remove(temp.size() - 1);
            }
        }
    }
}

