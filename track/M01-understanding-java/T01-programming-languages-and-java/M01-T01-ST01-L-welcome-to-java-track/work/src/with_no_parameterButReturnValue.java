public class with_no_parameterButReturnValue {
    public static void main(String[] args) {
        int c = add();
        System.out.println(c);
    }

    static int add() {
        int num1 = 45;
        int num2 = 455;
        int res = num1 + num2;
        return res;
    }
}
