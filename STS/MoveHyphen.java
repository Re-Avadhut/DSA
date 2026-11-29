package STS;

//Move Hyphen to the Beginning
//move all '-' to the front in a single traversal, keep order of other chars
//traverse from the END: i = next write slot, j = reader
//tc: O(n) sc: O(1)

public class MoveHyphen {
    // Approach 1: using swap
    static void moveHyphenSwap(char str[]) {
        int i = str.length - 1;
        for (int j = i; j >= 0; j--)
            if (str[j] != '-') {
                char c = str[i];
                str[i] = str[j];
                str[j] = c;
                i--;
            }
    }

    // Approach 2: copy non-hyphens to the end, then fill front with '-'
    static void moveHyphenCopy(char str[]) {
        int i = str.length - 1;
        for (int j = i; j >= 0; j--)
            if (str[j] != '-')
                str[i--] = str[j];
        while (i >= 0)
            str[i--] = '-';
    }

    public static void main(String[] args) {
        char str1[] = "Code- 4 -lyf".toCharArray();
        moveHyphenSwap(str1);
        System.out.println(String.valueOf(str1));

        char str2[] = "I - love--Java".toCharArray();
        moveHyphenCopy(str2);
        System.out.println(String.valueOf(str2));
    }
}
