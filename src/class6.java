import java.util.Scanner;

public class class6 {
    //Write a function findMaximum(int a, int b) that returns the larger of two numbers. if the number are same then retunr any one of those

    static int findMaximum (int a, int b){
//        if(a > b){
//            return a;
//        }
//        else{
//            return b;
//        }

        return Math.max(a,b); //java defined function
    }
    static void main() {

        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int a =sc.nextInt();
        System.out.println("Enter the second number : ");
        int b=sc.nextInt();

        System.out.println(findMaximum(a,b));
        


    }
}
