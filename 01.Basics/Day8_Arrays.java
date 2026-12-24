import java.util.Scanner;

static void main() {

    // 1 D array
    // find the maximum number of array
    // int arr[] = {23,53,15,55};
    // int maxValue = arr[0];

    // for(int i = 0;i<arr.length;i++){
    // if(arr[i] < maxValue){
    // maxValue = arr[i];
    // }
    // }
    // System.out.println(maxValue);

    // Scanner sc = new Scanner(System.in);

    int array[] = new int[4];
    
    // for(int i = 0; i<=array.length-1;i++){
    // System.out.println("provide value of array" + i);

    // array[i] = sc.nextInt();

    // }

    // for(int val:array){
    // System.out.println(val);
    // }
    // declaration

    // int arr[];

    // // allocation
    // arr = new int[4];

    // // init
    // int brr[] = {3,32,3};

    // for(int val: brr){
    // System.out.println(val);
    // }
    
    // for(int index = 0; index<=brr.length-1;index++){
    // System.out.println(brr[index]);
    // }

    // System.out.println("first value " + brr[0]);
    // System.out.println("second value " + brr[1]);
    // System.out.println("third value " + brr[2]);

    
    // 2D array
//     int arr[][] = new int[3][4];

//    int brr[][] = { 
//         { 2, 5 ,4},
//         { 7, 3 ,4,3}, 
//         { 5, 3,8 }, 
//     };
    

//         int rowLength = brr.length;
//         // int colLength = brr[0].length;
//         // System.out.println(brr[1].length);
        
//         for(int row=0;row<=rowLength-1;row++){
//             int colLength = brr[row].length;
//             for(int col=0;col<=colLength-1;col++){
                
//                 System.out.print(brr[row][col]+ " ");
//             }
//             System.out.println();
//         }


// int arr[][] =  new int[2][3];

// Scanner sc  = new Scanner(System.in);

//     for(int i = 0; i<=arr.length-1;i++){
//         for(int j = 0; j<=arr[i].length-1; j++){
//             System.out.println("Provide value for row = " + i + "\n" + " provide value for column " + j);
            
//              arr[i][j] = sc.nextInt();
//         }
        
//     } 
//     for(int row=0;row<=arr.length-1;row++){
//         for(int col=0;col<=arr[row].length-1;col++){
//             System.out.print(arr[row][col] + " ");
//         }
//         System.out.println();
//     }


int arr[][] = {{4,23,5},{14, 55,3}};
int maxValue = arr[0][0];

    for(int i=0;i<arr.length;i++){
        for(int j = 0; j<arr[i].length; j++){
            if(arr[i][j] < maxValue){
                maxValue = arr[i][j];
            }
        }
    }
    System.out.println(maxValue);

}