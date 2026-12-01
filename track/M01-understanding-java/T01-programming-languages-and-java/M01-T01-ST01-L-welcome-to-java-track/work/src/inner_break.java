public class inner_break {
    public static void main(String[] args) {
        outer: for (int i = 1; i <= 5; i++) { // naming in front of for loop is called as labeled loop and its can be of
                                              // anything like we can also say it as
                                              // kartik: for(condition1: condition2 : condition3){}
            inner: for (int j = 1; j <= 5; j++) {
                if (i == 3) {
                    break outer; // Here it will check for the outer labled for loop and break only through it...
                }
                System.out.println("i : " + i + " j : " + j);
            }
            System.out.println();
        }
    }

}