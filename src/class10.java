import java.util.Scanner;

public class class10 {


    static int sumDigit(int num){
        // the sum of digit of the num 1234

        int sum =0;

        while(num !=0) {
            int last_num = num % 10; // the last number of that digit : eg. 1 -> 1
            sum = sum + last_num; // 0-> 4 -> 4+3=7 -> 7+2=9 -> 9+1=10
            num = num/10; // 1234 -> 123 -> 12 -> 1 -> 0
        }

        // sum =10

        return sum;

    }
    static void main() {

        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();

        int count =0;
        for (int i=1 ; i<=n ;i++){
            int sum = sumDigit(i); // the sum of digit of i
            if(sum % 2 ==0) {
                System.out.println(i);
                count++;
            }

        }

        System.out.println("The number of good number is "+count);

    }
}
