class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> list = new ArrayList<>();
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        list.add(new ArrayList<>());
        list.add(new ArrayList<>());
        for(int i : nums1) set1.add(i);
        for(int i : nums2) set2.add(i);

        for(int i : set1){
            if(!set2.contains(i)){
                list.get(0).add(i);
            }
        }

        for(int i : set2){
            if(!set1.contains(i)){
                list.get(1).add(i);
            }
        }
        return list;
    }
}