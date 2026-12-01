public class even_for {
    public static void main(String[] args) {
        for (int i = 0; i <= 20; i++) {
            if (i % 2 != 0) {
                continue;
            }
            System.out.println(i);
        }
    }
}
// here if we change the "Not equal " to symbol with equal to then it will be
// for odd number programm
