public class class12 {


    static class bankAccount{
        String accountHolder;
        double balance;

        //constructors : parametarised constructor
        public bankAccount (String name, double bal){
            accountHolder = name;
            balance = bal;
        }


        public void displayBalance(){
            System.out.println("the account holder name : "+ accountHolder);
            System.out.println("the balance in this account is : "+ balance);
        }
    }


    static class car{
        int no_wheel;
        String color;


        // non parametarised constructor

        //constructor overloading
        public car(){
            no_wheel = 4;
            color ="green";
        }

        public car(int nw, String col){
            no_wheel=nw;
            color=col;
        }

        public car(int nw){
            no_wheel = nw;
        }

        // if you don't define any constructor then java will create this empty constructor for you.
//        public car(){
//           // empty
//        }

        public void printSpecification(){
            System.out.println("the number of wheels "+no_wheel);
            System.out.println("the color is  "+color);
        }

    }


    // method overloading

    public static int sum(int a , int b){
        return a+b;
    }

    // in java if we want to create multiple function with the same name
    // 1. the methods should have different arguments (type , different number or both )
    // 2. changing the return type won't solve the problem

    public static int sum(int c, int d,int e){
        return c+d;
    }


    static void main() {

        bankAccount ba=new bankAccount("sanglap",200.23);
//        ba.displayBalance();

        car cr=new car();
        cr.printSpecification();


        car cr2=new car(3,"red");
        cr2.printSpecification();

        car cr3=new car(6);
        cr3.printSpecification();

//        System.out.println(sum(10,20));

//        System.out.println(sum(10,20,30));

    }
}
