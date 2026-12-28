class Solution {
    int target;
    List<List<Integer>> result;
    int candidates[];
    int n;

    public void solve(int i, List<Integer> list, int sum) {
        if (sum == target) {
            result.add(new ArrayList<>(list));
            return;
        }

        if (sum > target || i >= n) {
            return;
        }

        list.add(candidates[i]);
        solve(i + 1, list, sum + candidates[i]);
        list.remove(list.size() - 1);
        while (i + 1 < n && candidates[i] == candidates[i + 1])
            i++;
        solve(i + 1, list, sum);
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        this.candidates = candidates;
        this.result = new ArrayList<>();
        this.target = target;
        this.n = candidates.length;
        int sum = 0;
        solve(0, new ArrayList<>(), sum);
        return result;
    }
}