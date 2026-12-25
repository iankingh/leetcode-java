/*
 * @lc app=leetcode id=1089 lang=java
 *
 * [1089] Duplicate Zeros
 */

// @lc code=start
class Solution {
    public void duplicateZeros(int[] arr) {
        int write = arr.length;
        for (int value : arr) {
            if (value == 0) write++;
        }
        // Work backwards in the expanded array, ignoring the truncated tail.
        for (int read = arr.length - 1; read >= 0; read--) {
            int value = arr[read];
            if (--write < arr.length) arr[write] = value;
            if (value == 0 && --write < arr.length) arr[write] = 0;
        }
    }
}
// @lc code=end
