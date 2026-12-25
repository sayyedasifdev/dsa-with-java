import java.util.Scanner;

static int findAvarage(int num1, int num2 , int num3){
    int avg = (num1+num2+num3)/3;

    return  avg;
}

static int volumeOfCuboid(int l,int w, int h){
    int valume = l*w*h;

    return  valume;
}


static void main () {
    // 1. Write a program to print Hello student on the screen.
    System.out.println(findAvarage(2, 5, 5));

    // 2. Write a Java program to calculate volume of a cuboid.
    System.out.println(volumeOfCuboid(5, 5, 35));

    // 3. Write a program to ask user about the cost price and selling price of bananas per dozen. Calculate the profit or loss earned upon selling 25 bananas.

    // Scanner sc = new Scanner(System.in);

    // System.out.print("cost price of of bananas per dozen: ");
    // int costPrice = sc.nextInt();

    // System.out.print("selling price of of bananas per dozen: ");
    // int sellingPrice = sc.nextInt();

    // int profit = sellingPrice-costPrice <0 ? 0:sellingPrice-costPrice;
    // int loss = costPrice-sellingPrice >0 ? costPrice-sellingPrice : 0;


    
    // System.out.println("you have " + profit + " profit and " + loss + " loss in per Dozen bananas ");

    

}