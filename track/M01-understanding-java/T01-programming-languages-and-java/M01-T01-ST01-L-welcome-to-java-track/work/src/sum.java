public class sum {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 1; i <= 10; i++) {
            count = i + count;
        }
        System.out.println(count);
    }
}
