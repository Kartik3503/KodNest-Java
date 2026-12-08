public class with_paramterand_with_return_value {
    public static void main(String[] args) {
        int d = add(40, 540);
        System.out.println(d);
    }

    static int add(int num1, int num2) {
        int res = num1 + num2;
        return res;
    }
}
