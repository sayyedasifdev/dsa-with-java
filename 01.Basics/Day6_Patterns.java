public class Day6_Patterns {
    static void main() {
        // pattern 1 . Print a solid square of size n.

        // int n = 4;

        // for(int row = 1; row<=n; row++){
        // for(int col = 1; col<=n;col++){
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // pattern 2. print a right trinagle

        // int n = 5;

        // for(int row = 1; row <=n; row++){
        // for(int col = 1; col<=row; col++){
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // patteren 3. print a parrelogram

        // int n = 5;
        // for (int row = 1; row <= n; row++) {

        // // for each row

        // // spaces
        // for (int col = 1; col <= n - row; col++) {
        // System.out.print(" ");
        // }
        // // star
        // for (int col = 1; col <= n; col++) {
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // patteren 3. payramid

        // int n = 5;

        // for(int row = 1; row<=n; row++){
        // // for each row
        // // spaces
        // for(int col = 1; col<=n-row;col++){
        // System.out.print(" ");
        // }

        // // stars
        // for(int col = 1; col<=2*row-1; col++){
        // System.out.print("*");
        // }
        // System.out.println();
        // }

        // patteren 4. inverted triangle

        // int n = 5;

        // for(int row = 1; row<=n;row++){

        // // spaces
        // for(int col = 1; col<=row-1;col++){
        // System.out.print(" ");
        // }
        // for(int col = 1; col<=2*n-row-(row-1);col++){
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // patteren 5. hallow rectangle or square

        // int n = 5;
        // for (int row = 1; row <= n; row++) {
        // for (int col = 1; col <= 6; col++) {
        // if (row == 1 || row == n) {
        // System.out.print("* ");
        // } else {
        // if (col == 1 || col == 6) {
        // System.out.print("* ");
        // } else {
        // System.out.print(" ");
        // }

        // }
        // }
        // System.out.println();
        // }

        // patteren 6. hallow right triangle

        // int n =12;

        // for(int row = 1; row<=n;row++){
        // if(row==1 || row==2 || row==n){
        // for(int col =1; col<=row;col++){
        // System.out.print("* ");
        // }
        // }else{
        // //1*
        // System.out.print("* ");
        // //spaces
        // for(int col=1;col<=row-2;col++){
        // System.out.print(" ");
        // }
        // // 1*
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // patteren 7. hollow pyramid
        // int n = 5;

        // for (int row = 1; row <= n; row++) {

        // // spaces
        // for (int col = 1; col <= n - row; col++) {
        // System.out.print(" ");
        // }
        // if(row==1|| row==n){
        // for(int col=1;col<=2*row-1;col++){
        // System.out.print("* ");
        // }
        // }else{
        // System.out.print("* ");
        // for(int col=1;col<=2*row-3;col++){
        // System.out.print(" ");
        // }
        // System.out.print("* ");
        // }

        // System.out.println(" ");
        // }

        // patteren 8. Hollow diamond

        // int n = 5;
        // for (int row = 1; row <= n; row++) {

        // // spaces
        // for (int col = 1; col <= n - row; col++) {
        // System.out.print(" ");
        // }
        // if(row==1){
        // for(int col=1;col<=2*row-1;col++){
        // System.out.print("* ");
        // }
        // }else{
        // System.out.print("* ");
        // for(int col=1;col<=2*row-3;col++){
        // System.out.print(" ");
        // }
        // System.out.print("* ");
        // }

        // System.out.println(" ");
        // }

        // // part 2
        // for(int row=1;row<=(n-1);row++){

        // //part1
        // for(int col=1;col<=row;col++){
        // System.out.print(" ");
        // }
        // if(row==(n-1)){
        // System.out.print("* ");
        // }else{
        // //1*
        // System.out.print("* ");

        // // 2*(n-row)-3
        // for(int col=1;col<=2*(n-row)-3;col++){
        // System.out.print(" ");
        // }
        // // 1*
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // patteren 9. Butterfly patteren;

        // int n = 5;
        // for (int row = 1; row <= n; row++) {
        //     // part1
        //     for (int col = 1; col <= row; col++) {
        //         System.out.print("* ");
        //     }

        //     // part 2
        //     for (int col = 1; col <= 2 * (n - row); col++) {
        //         System.out.print("  ");
        //     }

        //     // part 3
        //     for (int col = 1; col <= row; col++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // // inverted symetrical half
        // for (int row = 1; row <= n; row++) {
        //     // part 4
        //     for (int col = 1; col <= n - row + 1; col++) {
        //         System.out.print("* ");
        //     }

        //     // part 5
        //     for (int col = 1; col <= 2 * (row - 1); col++) {
        //         System.out.print("  ");
        //     }

        //     // part 6
        //     for (int col = 1; col <= n - row + 1; col++) {
        //         System.out.print("* ");
        //     }

        //     System.out.println();
        // }


        // patteren 10. numeric right triangle.
        // int n = 5;
    
        // for(int row=1;row<=n;row++){
        //     for(int col=1;col<=row;col++){
        //         System.out.print(col + " ");
        //     }
        //     System.out.println();
        // }

         // patteren 11. numeric right triangle + count number.
        // int n = 5;
        // int count = 1;
        // for(int row=1;row<=n;row++){
        //     for(int col=1;col<=row;col++){
        //         System.out.print(count + " ");
        //         count++;
        //     }
        //     System.out.println();
        // }


        // patteren 12. alphabet right triangle with Capital later.

        // int n = 5;
        // for(int row=1;row<=n;row++){
        //     for(int col=1;col<=row;col++){
        //         int a = n-col;
        //         int b = 'A';
        //         int answer = a+b;
        //         char ansChar = (char)answer;

        //         System.out.print(ansChar + " ");
        //     }
        //     System.out.println();
        // }
    }

}
