import java.util.Scanner;

public class BasicOperators {

    static void printByte() {
        System.out.println("Integer " + Integer.BYTES + " byte");
        System.out.println("Character " + Character.BYTES + " byte");
        System.out.println("Float " + Float.BYTES + " byte");
        System.out.println("Double " + Double.BYTES + " byte");
    }

    static void assignChar(char ch) {

        int inc = ++ch;

        char changeChar = (char) inc;

        System.out.println(changeChar);
    }

    static void main() {
        // 1. Write a program to calculate size of Integer, Character, Float and Double
        // in bytes (using Wrapper classes like Integer.BYTES).
        // printByte();

        // 2. Assign 'A' to a char variable. Change it to 'B' using the increment
        // operator.

        // assignChar('A');

        // 3. Write a program to swap values of two int variables.
        // int a = 10;
        // int b = 20;

        // int c = a;
        // a = b;
        // b = c;

        // System.out.println("first value of a " + a);
        // System.out.println("first value of b " + b);

        // 3. Swap values of two int variables without using a third variable.
        // int val1 = 50;
        // int val2 = 120;
        // val1 = (val1 + val2); // 170
        // val2 = (val1 - val2);
        // val1 = (val1-val2);
        // System.out.println("first value of val1 " + val1);
        // System.out.println("first value of val2 " + val2);

        // 4. Swap values of two int variables without using + or - operators (use
        // Bitwise
        // XOR).
        // int a = 20;
        // int b = 32;

        // a = a ^ b;
        // b = b ^ a;
        // a = b ^ a;
        // System.out.println(a);
        // System.out.println(b);

        // 5. Swap values of two int variables in a single line arithmetic expression.

        // int a = 20;
        // int b = 10;
        // a = (a+b)-(b=a);

        // System.out.println(a);
        // System.out.println(b);

        // 6. Input a three-digit number and display the sum of the digits.
        // Scanner sc = new Scanner(System.in);

        // int sumDigit = 0;

        // System.out.print("enter first digit ");
        // int v1 = sc.nextInt();
        // sumDigit += v1;

        // System.out.print("enter second digit ");
        // int v2 = sc.nextInt();
        // sumDigit += v2;

        // System.out.print("enter third digit ");
        // int v3 = sc.nextInt();
        // sumDigit += v3;

        // System.out.println("\n sum of of three digit is : " + sumDigit + " \n");
        // sc.close();

        // 7. Find the ASCII code of the character +.

        // char ch = '+';

        // int ascii = (int)ch;
        // System.out.println(ascii);

        // 8. Make the last digit of a number stored in a variable zero. (Example:
        // x=2345 x=2340).

        // int x = 23132;
        // x = (x/10) * 10 ;

        // System.out.println(x);


        // 9. Input a number and a digit. Append the digit to the number. (Example:
        // number=234, digit=9 2349).

        Scanner sc = new Scanner(System.in);

        int number = 234;
        System.out.println("enter a digit " + number + " to append a last (0-9)");

        int digit = sc.nextInt();
        
        number = number*10+digit;

        System.out.println(number);

    }
}
