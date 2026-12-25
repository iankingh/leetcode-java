/*
 * @lc app=leetcode id=977 lang=java
 *
 * [977] Squares of a Sorted Array
 */

// @lc code=start
class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] squares = new int[nums.length];
        int left = 0, right = nums.length - 1;
        for (int dest = nums.length - 1; dest >= 0; dest--) {
            int value = Math.abs(nums[left]) > Math.abs(nums[right]) ? nums[left++] : nums[right--];
            squares[dest] = value * value;
        }
        return squares;
    }
}
// @lc code=end
