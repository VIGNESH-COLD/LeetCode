class Solution {
    List<List<Integer>> res;

    public void solve(int index, int sum, int[] candidates, int target, List<Integer> ds) {
        if (sum == target) {
            res.add(new ArrayList<>(ds));
            return;
        }

        if (sum > target || index >= candidates.length) {
            return;
        }

        ds.add(candidates[index]);
        solve(index, sum + candidates[index], candidates, target, ds);
        ds.remove(ds.size() - 1);
        solve(index + 1, sum, candidates, target, ds);
        return;
        
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        this.res = new ArrayList<>();
        solve(0, 0, candidates, target, new ArrayList<>());
        return res;
    }
}