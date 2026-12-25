/*
 * @lc app=leetcode id=1 lang=java
 *
 * [1] Two Sum
 */

// @lc code=start
class Solution {
    public int[] twoSum(int[] nums, int target) {
        java.util.Map<Integer, Integer> seen = new java.util.HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer match = seen.get(target - nums[i]);
            if (match != null) {
                return new int[] {match, i};
            }
            seen.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two-sum solution");
    }
}
// @lc code=end
