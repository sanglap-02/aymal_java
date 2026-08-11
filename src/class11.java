public class class11 {


    // how to create a class ?
    public static class car {

        //attributes

        int no_wheel;
        String Transmission_type;
        int top_speed;
        String color ;


        //functions

        public void start_car(){
            System.out.println("the car is starting");
        }

        public  String get_color(){
            return color ;
        }
        public void print_specs(){
            System.out.println(top_speed);
            System.out.println(Transmission_type);
            System.out.println(color);
            System.out.println(no_wheel);
        }


        //constructor

    }

    static void main() {

        // how can we create objects

        car lambo = new car(); // this is an object of the car class
        // we access the attribites and the function of a class by dot operator

        lambo.top_speed = 100;
        lambo.Transmission_type="automatic";
        lambo.color="red";
        lambo.no_wheel=4;

        lambo.print_specs();

        lambo.start_car();
        System.out.println(lambo.get_color());


        lambo.print_specs();



        car maruti = new car();




    }
}
