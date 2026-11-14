package DAALab;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BipartiteMatching {
    private static List<List<Integer>> compatibility;
    private static int[] matchedPackage;
    private static boolean[] visited;

    private static boolean findMatch(int packageIndex) {
        for (int van : compatibility.get(packageIndex)) {
            if (visited[van]) {
                continue;
            }
            visited[van] = true;

            if (matchedPackage[van] == -1
                    || findMatch(matchedPackage[van])) {
                matchedPackage[van] = packageIndex;
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int packages = scanner.nextInt();
        int vans = scanner.nextInt();

        compatibility = new ArrayList<>();
        for (int i = 0; i < packages; i++) {
            compatibility.add(new ArrayList<>());
            int compatibleVans = scanner.nextInt();
            for (int j = 0; j < compatibleVans; j++) {
                compatibility.get(i).add(scanner.nextInt() - 1);
            }
        }

        matchedPackage = new int[vans];
        Arrays.fill(matchedPackage, -1);
        int maximumMatching = 0;

        for (int packageIndex = 0; packageIndex < packages; packageIndex++) {
            visited = new boolean[vans];
            if (findMatch(packageIndex)) {
                maximumMatching++;
            }
        }

        System.out.println("Maximum Matching: " + maximumMatching);
        scanner.close();
    }
}
