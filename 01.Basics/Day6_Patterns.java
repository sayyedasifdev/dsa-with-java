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

        // patteren 5. hallow

        // int n = 5;
        // for (int row = 1; row <= n; row++) {
        //     for (int col = 1; col <= 6; col++) {
        //         if (row == 1 || row == n) {
        //             System.out.print("* ");
        //         } else {
        //             if (col == 1 || col == 6) {
        //                 System.out.print("* ");
        //             } else {
        //                 System.out.print("  ");
        //             }

        //         }
        //     }
        //     System.out.println();
        // }

    }

}
