public class pattern9 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= 5 - i + 1; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                // System.out.print("*");
                System.out.print(j);
            }
            System.out.println();
        }
        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= i; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * (5 - i + 1) - 1; j++) {
                // System.out.print("*");
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

// 1
// 123
// 12345
// 1234567
// 123456789
// 123456789
// 1234567
// 12345
// 123
// 1
// this will be the output for the if we get to print the value of 'j'
// and if we get to print the value of '*' then also will be its symbol same the
// only change that occurs inside it will be it having the * out there....