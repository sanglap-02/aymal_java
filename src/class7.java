public class class7 {

    static int a =10; // global variable

    static int dummy1(int b){

        b=100;

        return b;

    }
    static void dummy2(int[] ar){
        ar[0] =100;

    }

    static void main() {
        int b=20; // primitive
        int[] arr= {1,2,3}; //non-primitive

        System.out.println(b);
        System.out.println(arr[0]);

        b=dummy1(b);
        dummy2(arr);

        System.out.println("after change");
        System.out.println(b);
        System.out.println(arr[0]);


        System.out.println(arr);


    }
}
