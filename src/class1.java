import java.util.Scanner;

public class class1 {

    static void main() { // main process



//        comments
//        System.out.println("Hello world !");

        // Data types and variable

        /*

        integers :  1, 2, -10
        floats : 1.23,4.34
        Strings : "Hellow" , "sanglap"
        Booleans : true , false
        char : 'a' , 'v'

         */

//        <data type> <name> = <value>

        int a =100;
        float f = 1.2334f;
        char c='a';
        boolean b=true;
        String str="hello";

//        System.out.println(a);
//        System.out.println(f);
//        System.out.println(c);
//        System.out.println(b);
//        System.out.println(str);

        // primitive and non primitive datatypes
//        primitive : are datatypes which are independent of other datatypes

//        System.out.println("The value of a is " + a + " the value of c is " + c);


        // [Question] : write a java program which will take an integer input from the user and print it

        // this is how we can create a scanner object


        Scanner sc=new Scanner(System.in);

//        System.out.println("Please enter your name : ");
//
//        String i= sc.next();
//
//        System.out.println("Good morning : " + i);


        // Mathemathecal and logical operator
        // MO :

        //[question] write a java program which will take 2 integers and print their sum

        System.out.println("Enter the first number");
        int num1 = sc.nextInt();

        System.out.println("Enter the second number");
        int num2=sc.nextInt();

        int sum=num1 + num2;

        System.out.println("The sum of num1 and num2 is : "+ (num1 + num2));













    }

}
