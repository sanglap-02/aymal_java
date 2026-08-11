public class class3 {
    static void main() {
        /*
        1. Data types
        2. variable
        3. Mathetical and logical operator
        4. conditional statements
        5. DFD data flow diagrams
         */

        int a =10;
        System.out.println(a);
        a++;  // a= a+1;
        System.out.println(a);

        int b =20;
        System.out.println(b++); // post increment : first use the value and then increment, so the value fo the variable stays same at the same line
        System.out.println(b);

        int c =30;
        System.out.println(++c); // pre increment : first increase the value and then use it, so the value gets updated at the same line
        System.out.println(c);

//        int i=1;

        for ( int i=1 ; i<=10; i+=2){
            System.out.print(i+" ");
        }
        // the variables that you define inside the for loop will only be valid inside the loop

//        System.out.println(i);
//        System.out.println(k);


        System.out.println();
//        int i=1;
//        while ( i<=10 ){
//            System.out.print(i+" ");
//            i++;
//        }

        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                System.out.print("* ");
            }
            System.out.println();
        }








    }
}
