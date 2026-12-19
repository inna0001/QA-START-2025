package org.prog;

//TODO: 1. Add class Plane which has current passengers count,
// max passengers cound and flight ID as string "AA-1001"
// 2. Create new Plane, set passengers, max apssengers and flight id

public class Session6HomeWorkInna {

    /**
     * ###############################
     * ###[aliceCar@Car]##############
     * #######s3->[]##################
     * #####[s1->"some string"]#######
     * ######[s2->""]#################
     * ##################[bobCar@Car]#
     * ###############################
     * ###############################
     */

    public static void main(String[] args) {
        CarHomeWork aliceCar = new CarHomeWork();
        CarHomeWork bobCarHomeWork = new CarHomeWork();
        Plane planeInna = new Plane();

        aliceCar.color = "blue";
        aliceCar.model = "3";
        bobCarHomeWork.color = "red";

        planeInna.maxPassengers = 100;
        planeInna.currentAmount = 55;
        //    planeInna.flightID = "AA-1001";

        System.out.println(planeInna.flightID);
        System.out.println(planeInna.currentAmount);
        System.out.println(planeInna.maxPassengers);



//        System.out.println(aliceCar.color);
//        System.out.println(bobCar.color);

//        aliceCar.goTo();
//        bobCarHomeWork.goTo();

//        aliceCar.refuel(25, "diesel");
//        bobCarHomeWork.refuel(15, "gasoline");

        aliceCar.destination();
        bobCarHomeWork.destination();

//        System.out.println(aliceCar.model);
//        System.out.println(bobCar.model);
//
//        String s1 = "some string";
//        String s2 = "";
//        String s3 = null;


    }
}
