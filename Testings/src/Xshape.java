public class Xshape {
    public static void main(String[] args) {
        int num = 12345;
        int temp = num;
        int count = 0;

        // Count digits
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        // Extract digits
        int[] digits = new int[count];
        temp = num;
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        // Print pattern
        for (int i = 0; i < count; i++) {
            for (int j = 0; j < count; j++) {
                if (i <= count / 2) {
                    if (j == i)
                        System.out.print(digits[i]);
                    else if (j == count - i - 1)
                        System.out.print(digits[count - i - 1]);
                    else
                        System.out.print(" ");
                } else {
                    if (j == count - i - 1)
                        System.out.print(digits[count - i - 1]);
                    else if (j == i)
                        System.out.print(digits[i]);
                    else
                        System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
