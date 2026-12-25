import java.util.Arrays;

class Case1089 {
    public static void main(String[] args) {
        for (int size = 0; size <= 10; size++) {
            for (int mask = 0; mask < (1 << size); mask++) {
                int[] values = new int[size], expected = new int[size];
                int write = 0;
                for (int i = 0; i < size; i++) {
                    values[i] = (mask & (1 << i)) == 0 ? 0 : i + 1;
                    if (write < size) expected[write++] = values[i];
                    if (values[i] == 0 && write < size) expected[write++] = 0;
                }
                new Solution().duplicateZeros(values);
                assert Arrays.equals(values, expected) : mask;
            }
        }
    }
}
