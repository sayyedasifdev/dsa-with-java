import java.math.BigInteger;
import java.util.Scanner;

public class Day4_TakingInput {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter first Number");
        int firstNum = sc.nextInt();
        System.out.println("Enter second Number");
        int secondNum = sc.nextInt();

        int ans = firstNum + secondNum;

        System.out.println("enter big number");
        BigInteger bg = sc.nextBigInteger();

        System.out.println("Enter a float value");
        float floatVal = sc.nextFloat();

        System.out.println("Enter a value for shortValue");
        short shortVal = sc.nextShort();

        System.out.println("answer is :" + ans);
        System.out.println("Big Number is " + bg);
        System.out.println("Short value is " + shortVal);
        System.out.println("float value is " + floatVal);

        sc.close();
    }

}

