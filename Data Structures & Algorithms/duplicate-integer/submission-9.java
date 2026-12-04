class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> vals = new HashSet<>();
        for (int num : nums) {
            vals.add(num);
        }

        return !(vals.size() == nums.length);
    }
}