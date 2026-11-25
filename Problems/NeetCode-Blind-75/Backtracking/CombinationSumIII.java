import java.util.ArrayList;
import java.util.List;

public class CombinationSumIII {
  public List<List<Integer>> combinationSum3(int k, int n) {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> output = new ArrayList<>();
    int[] candidates = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
    int index = 0;
    int count = 0;
    int target = n;
    solve(candidates, target, index, ans, output, count, k);
    return ans;
  }

  static void solve(int[] candidates, int target, int index, List<List<Integer>> ans, List<Integer> output, int count,
      int k) {

    if (count > k) {
      return;
    }

    if (count == k && target == 0) {
      ans.add(new ArrayList(output));
      return;
    }
    if (index >= candidates.length || target < 0) {
      return;
    }
    // include, exclude pattern
    // include
    output.add(candidates[index]);
    solve(candidates, target - candidates[index], index + 1, ans, output, count + 1, k);
    // exclude
    output.remove(output.size() - 1);
    // to generate unique combinations
    while (index + 1 < candidates.length && candidates[index] == candidates[index + 1]) {
      index++;
    }
    solve(candidates, target, index + 1, ans, output, count, k);
  }
}