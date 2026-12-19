package org.prog;

import java.util.Random;
import java.util.UUID;

//TODO: Create new Plane, set passengers, max passengers and flight id
// 1. write method that will tell how many seats are still available.
// 2. Write code which will fill plane with:
// - random max passsengers from [100 to 200]
// - random passengers on board up to maxPassengers;
// - random flight id as UUID
// 3. print number of planes with half or less seats taken
public class Session7HomeWorkInna {

    public static void main(String[] args) {
        Plane planeInna = new Plane();
        planeInna.maxPassengers = 20;
        planeInna.currentAmount = 5;
      //  planeInna.flightID = "AA-1000";

        System.out.println(planeInna.flightID);
        System.out.println(planeInna.currentAmount);
        System.out.println(planeInna.maxPassengers);

        // 1. write method that will tell how many seats are still available.
        int freeSeats = planeInna.maxPassengers - planeInna.currentAmount;
          System.out.println(freeSeats + " - seats are available");


        // 2. Write code which will fill plane with:
        // - random max passsengers from [100 to 200]
        Random random = new Random();
        for (int i = 0; i < 50; i++) {
            System.out.println(random.nextInt(100, 200));
        }



        // - random passengers on board up to maxPassengers;
        Random random1 = new Random();
        for (int i = 0; i <  planeInna.maxPassengers; i++) {
            System.out.println(random.nextInt(0, planeInna.maxPassengers));
        }


        // - random flight id as UUID
        String newString = (" ID has plane");
        System.out.println(UUID.randomUUID().toString() + newString);





        //3. print number of planes with half or less seats taken


        Plane plane1 = new Plane();
        plane1.maxPassengers = 30;
        plane1.currentAmount = 30;
        Plane plane2 = new Plane();
        plane2.maxPassengers = 40;
        plane2.currentAmount = 40;
        Plane plane3 = new Plane();
        plane3.maxPassengers = 50;
        plane3.currentAmount = 50;
        Plane plane4 = new Plane();
        plane4.maxPassengers = 60;
        plane4.currentAmount = 60;
        Plane plane5 = new Plane();
        plane5.maxPassengers = 70;
        plane5.currentAmount = 70;
        Plane plane6 = new Plane();
        plane6.maxPassengers = 80;
        plane6.currentAmount = 40;



        int task3 = 0;
        Plane[] planes= {planeInna, plane1,plane2,plane3,plane4, plane5,plane6};
         for (int i = 0; i < planes.length; i++) {
            if (planes[i].currentAmount <= planes[i].maxPassengers /2) {
                 task3++;

            }
        }
        System.out.println(task3);
        }
}
