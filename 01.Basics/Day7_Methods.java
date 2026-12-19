public class Day7_Methods {

    static void WELCOMEMESSAGE() {
        System.out.println("Hellow welcome to your Greeting");
    }

    static int Add(int a, int b) {
        int sum = a + b;

        return sum;
    }

    static void  IsEven(int num) {
        boolean  CheckEven;

        if(num%2 == 0){
            CheckEven = true;
        }else{
            CheckEven = false;
        }
        System.out.println(CheckEven);
    }

    static int GetLargestNum(int num1 , int num2){
        if(num1>num2){
            
            return num1;
        }else{
            return num2;
        }
    }

    static  void MultipleNum(int a , int b){
        int anser = a*b;
        System.out.println(anser);
    }
    
    static void main() {
        WELCOMEMESSAGE();
        int result = Add(1, 2);
        System.out.println(result);
        IsEven(20);
        int num = GetLargestNum(242,42);
        System.out.println("largest Number " + num);
        MultipleNum(20, 12);
    }
}
