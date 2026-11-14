package DAALab;

import java.util.Arrays;
import java.util.List;

public class BipartiteMatching {
    static int maximum(List<List<Integer>> graph, int rightVertices) {
        int[] match = new int[rightVertices];
        Arrays.fill(match, -1);
        int result = 0;
        for (int left = 0; left < graph.size(); left++)
            if (augment(graph, left, new boolean[rightVertices], match)) result++;
        return result;
    }

    private static boolean augment(
            List<List<Integer>> graph,
            int left,
            boolean[] seen,
            int[] match) {
        for (int right : graph.get(left))
            if (!seen[right]) {
                seen[right] = true;
                if (match[right] == -1
                        || augment(graph, match[right], seen, match)) {
                    match[right] = left;
                    return true;
                }
            }
        return false;
    }
}
