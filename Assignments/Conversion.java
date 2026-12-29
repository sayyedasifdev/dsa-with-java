import java.util.Scanner;

public class Conversion {

    static void main() {
        // 1 . Assume 1 USD = 184.23 PKR. Take amount in PKR and convert to USD.
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a pkr \n");

        double pkr = sc.nextDouble();
        double DollerRate = 184.23;
        double conversion = (pkr/DollerRate);
        
        System.out.println("Your USD amount is " + conversion);
        sc.close();
        
    }
}
