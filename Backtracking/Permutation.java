package Backtracking;
import java.util.*;
class Permutation {
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        boolean[] used = new boolean[nums.length];

        solve(nums, new ArrayList<>(), used);

        return ans;
    }

    void solve(int[] nums, List<Integer> temp, boolean[] used) {

        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (!used[i]) {

                temp.add(nums[i]);
                used[i] = true;

                solve(nums, temp, used);

                temp.remove(temp.size() - 1);
                used[i] = false;
            }
        }
    }
}
