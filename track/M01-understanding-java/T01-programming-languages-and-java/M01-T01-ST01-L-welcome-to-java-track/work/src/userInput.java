import java.util.Scanner;

public class userInput {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("Enter the byte value : ");
    byte a = scan.nextByte();
    System.out.println("Byte value is : " + a);

    System.out.println("Enter the short value : ");
    short b = scan.nextShort();
    System.out.println("Short value is : " + b);

    System.out.println("Enter the integer value : ");
    int c = scan.nextInt();
    System.out.println("Integer value is : " + c);

    System.out.println("Enter the Long value : ");
    Long d = scan.nextLong();
    System.out.println("Long value is : " + d);

    System.out.println("Enter the float value : ");
    Float e = scan.nextFloat();
    System.out.println("Float value is : " + a);

    System.out.println("Enter the Double value : ");
    Double f = scan.nextDouble();
    System.out.println("float value is : " + f);

    System.out.println("Enter the Boolean value : ");
    boolean g = scan.nextBoolean();
    System.out.println("Boolean value is : " + g);
  }
}
