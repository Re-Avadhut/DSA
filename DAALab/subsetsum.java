package DAALab;

import java.util.Scanner;

class subsetsum {
    static int findSubsets(int[] values, int index, int target,
            String subset, StringBuilder output) {
        if (index == values.length) {
            if (target == 0) {
                output.append("[").append(subset).append("]\n");
                return 1;
            }
            return 0;
        }

        String next = subset.isEmpty() ? "" : subset + ", ";
        return findSubsets(values, index + 1, target - values[index],
                next + values[index], output)
                + findSubsets(values, index + 1, target, subset, output);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] values = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        int target = scanner.nextInt();
        StringBuilder output = new StringBuilder();
        int count = findSubsets(values, 0, target, "", output);

        System.out.println("Number of subsets: " + count);
        System.out.print(output);
        scanner.close();
    }
}
