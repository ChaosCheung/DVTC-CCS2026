package dvtc.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class SubsetIterator {
    private SubsetIterator() {}

    public static List<int[]> allSubsets(int n, int k) {
        List<int[]> result = new ArrayList<>();
        int[] buffer = new int[k];
        build(result, buffer, 0, 1, n, k);
        return result;
    }

    private static void build(List<int[]> out, int[] buffer, int depth, int start, int n, int k) {
        if (depth == k) {
            out.add(Arrays.copyOf(buffer, buffer.length));
            return;
        }
        for (int value = start; value <= n - (k - depth) + 1; value++) {
            buffer[depth] = value;
            build(out, buffer, depth + 1, value + 1, n, k);
        }
    }
}
