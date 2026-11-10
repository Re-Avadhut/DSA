package DAALab;

import java.util.Arrays;

public class warshall {

    static void warshall(int[][] a) {
        int n = a.length;
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (a[i][k] != 0 && a[k][j] != 0)
                        a[i][j] = 1;

        for (int[] row : a)
            System.out.println(Arrays.toString(row));
    }

    public static void main(String[] args) {
        int[][] graph = {
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1},
                {0, 0, 0, 0}
        };

        warshall(graph);
    }
}
