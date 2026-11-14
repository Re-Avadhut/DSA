package DAALab;

public class FloydWarshall {
    static void shortest(int[][] distance, int inf) {
        int n = distance.length;
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (distance[i][k] < inf && distance[k][j] < inf)
                        distance[i][j] = Math.min(
                                distance[i][j],
                                distance[i][k] + distance[k][j]);
    }
}
