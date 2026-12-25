import java.util.Arrays;

class Case1 {
    public static void main(String[] args) {
        Solution s = new Solution();
        assert Arrays.equals(s.twoSum(new int[]{3, 3}, 6), new int[]{0, 1});
        assert Arrays.equals(s.twoSum(new int[]{3, -2, 7}, 5), new int[]{1, 2});
        try {
            s.twoSum(new int[]{3}, 6);
            throw new AssertionError("Reused an index");
        } catch (IllegalArgumentException expected) {
            // No pair exists.
        }
    }
}
