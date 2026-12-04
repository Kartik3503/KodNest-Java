public class pattern6 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int k = 1; k <= i; k++) { // for (int j = 5; j >= i; j--)
                System.out.print(" "); // we can use this for loop condition also

            }
            for (int j = 1; j <= 5; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
