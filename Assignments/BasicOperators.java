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

    }
}
