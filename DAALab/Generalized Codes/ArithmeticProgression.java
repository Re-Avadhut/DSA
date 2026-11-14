package DAALab;

public class ArithmeticProgression {
    static boolean isArithmetic(int[] a) {
        if (a.length < 2) return true;
        int difference = a[1] - a[0];
        for (int i = 2; i < a.length; i++)
            if (a[i] - a[i - 1] != difference) return false;
        return true;
    }
}
