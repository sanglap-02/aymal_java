public class class9 {
    static void main() {

        // Arrays
        // <datatype> [] <name of the array>

//        int a =a

        int[] arr = new int[5]; // empty array [0,0,0,0,0]
        int[] arr2= {10,42,39,400,509}; // [1,2,3,4,5]

        // access the elements in the array
        System.out.println(arr2[0]);
        System.out.println(arr2[1]);
        System.out.println(arr2[2]);
        System.out.println(arr2[3]);
        System.out.println(arr2[4]);

        // how to modify

        arr[0] =10;
        arr[1] =20;
        arr[2] =30;
        arr[3] =40;
        arr[4] =50;

        System.out.println(arr[3]);


        System.out.println(arr.length); // lenght an attribute of the array

        String str="sanglap";
        System.out.println(str.length()); // lenght is a method of the string

        String[] str_arr= {"sanglap","Ayman"};
        System.out.println(str_arr[1]);

        int[][] arr_2d = new int[3][3];
//        [0,0,0]
//        [0,0,0]
//        [0,0,0]




    }
}
