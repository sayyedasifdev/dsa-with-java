
static void printDigits(int num) {
    // jab mere num!= 0 ta tabtak kaleye processing chalega

    while (num != 0) {
        int digits = num % 10;
        System.out.println(digits);
        num = num / 10;
    }
}

static int countDigit(int num){

    int count = 0;
    while (num != 0) {
        count++;
        int digits = num % 10; 
        num = num/10;
    }
    return  count;
}

static int sumDigit(int num){

    int count = 0;
    while (num != 0) {
        
        int digits = num % 10; 
        count+=digits;
        num = num/10;
    }
    return  count;
}

static int reverseDigit(int num){

    int reverseNum = 0;
    while (num != 0) {
        int digits = num % 10;
        reverseNum = reverseNum * 10 + digits;
        num = num/10;
    }
    return  reverseNum;
}

static boolean isPalindrome(int num){
    int orignalNum = num;
    int reverseNum =reverseDigit(121);
   
    if(orignalNum==reverseNum){
        System.out.println("it is pallindrome");
        return true;
    }else{
        System.out.println("it is not  pallindrome");
        return false;
    }
}

static boolean isPrime(int num ) {
    
    for(int i  =2; i<=num-1;i++){
        if(num%i == 0){
          return false;
        }
    }
 
    return true;
}
static void main() {
    int num = 2423;
   
    System.out.println(isPrime(5));
    // Boolean pallindrome = isPalindrome(211);
    // System.out.println(pallindrome);
    // int reverse = reverseDigit(num);
    // System.out.println(reverse);

    // int sum = sumDigit(num);
    // System.out.println(sum);
    
    // printDigits(num);
    
    // int ans = countDigit(num);

}