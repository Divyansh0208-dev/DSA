class Solution {
    Set<List<Integer>> retlst;

    public void traverse(int[] nums, int n, int i, List<Integer> al) {
        retlst.add(al);

        if (i >= n) {
            return;
        }

        List<Integer> tempAl = new ArrayList<>(al);
        tempAl.add(nums[i]);

        traverse(nums, n, i + 1, tempAl);
        traverse(nums, n, i + 1, new ArrayList<>(al));
    }

    public List<List<Integer>> subsets(int[] nums) {
        retlst = new HashSet<>();
        traverse(nums, nums.length, 0, new ArrayList<>());
        return new ArrayList<>(retlst);
    }
}