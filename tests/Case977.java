import java.util.Arrays;

class Case977 {
    public static void main(String[] args) {
        Solution s = new Solution();
        for (int[] values : new int[][]{{-5, -3, -1}, {-4, -1, 0, 3, 10}, {-2, 2}, {0}, {}}) {
            int[] expected = Arrays.stream(values).map(v -> v * v).sorted().toArray();
            assert Arrays.equals(s.sortedSquares(values), expected);
        }
    }
}
