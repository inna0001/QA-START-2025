package org.prog.session2;

public class NomeWorkAutomationSession2 {

    /**
     * ####Car2.brand=Mazda##################
     * #####[car1]###########################
     * ######################################
     * ###########[car2]#####################
     * #################[]###################
     * ######################################
     * ################[car3]################
     * ########[carService]##########10######
     *
     *  int i = 10;    ???? i == j
     *  int j = 10;
     *  Car car1 = new Car();
     *  car1.color = red;
     *  Car car2 = new Car();
     *  car2.color = red;
     *  car1 == car2
     *  car1.equals(car2)
     * @param args
     */

    public static void main(String[] args) {
        System.out.println(Car2.brand);
        //Type verName =
//        int j = 10;
        HomeWorkCarService carService = new HomeWorkCarService();

//        String s1 = "something";
//        String s2 = "";
//        String s3 = null;
//        System.out.println(s1.length());
//        System.out.println(s2.length());
//        System.out.println(s3.length());

        Car2 aliceCar = new Car2();
        Car2 myWifesCar = aliceCar;

        Car2 innaCar = new Car2();




        carService.paintCar(aliceCar, null);
        System.out.println("Alice: " + aliceCar.color);
        System.out.println("My Wife's Car: " + myWifesCar.color);

        carService.paintCar(myWifesCar, "black");
        carService.paintCar(innaCar, "white");

        carService.polishCar(aliceCar);
        carService.polishCar(innaCar);

        Car2[] cars = new Car2[5];

        for (int i = 0; i < cars.length; i++) {
            cars[i] = new Car2();

            String[] colors = {"red", "black", "white", "blue", "green"};

            carService.paintCar(cars[i], colors[i]);
            carService.polishCar(cars[i]);
        }









        System.out.println("Alice: " + aliceCar.color);
        System.out.println("My Wife's Car: " + myWifesCar.color);





    }




    public static void smth(int i) {
        i += 1000; // --> 1010
        System.out.println("i " + i);
    }


}
