public class pattern8 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= 5 - i + 1; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= i; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 5 - i + 1; j++) {
                System.out.print(j + " ");
                System.out.print(j + " ");
            }
            System.out.println();

        }

    }
}

// 1
// 1 2
// 1 2 3
// 1 2 3 4
// 1 2 3 4 5
// 1 2 3 4 5
// 1 2 3 4
// 1 2 3
// 1 2
// 1
// this will be going to be the output of the 'j' that wil; be going to give
// this pattern....