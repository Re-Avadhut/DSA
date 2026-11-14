package DAALab;

import java.util.Scanner;

public class ArithmeticProgression {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        boolean isArithmeticProgression = true;
        if (n >= 2) {
            int commonDifference = values[1] - values[0];
            for (int i = 2; i < n; i++) {
                if (values[i] - values[i - 1] != commonDifference) {
                    isArithmeticProgression = false;
                    break;
                }
            }
        }

        if (isArithmeticProgression) {
            System.out.println("The array forms an arithmetic progression");
        } else {
            System.out.println("The array does not form an arithmetic progression");
        }

        scanner.close();
    }
}
