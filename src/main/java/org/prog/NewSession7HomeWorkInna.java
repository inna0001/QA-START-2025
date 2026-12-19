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
public class NewSession7HomeWorkInna {

    public static void main(String[] args) {
        Plane plane1 = new Plane();
        Plane plane2 = new Plane();
        Plane plane3 = new Plane();
        Plane plane4 = new Plane();
        Plane plane5 = new Plane();
        Plane plane6 = new Plane();

        Plane[] planes = {plane1, plane2, plane3, plane4, plane5, plane6};
        Random random = new Random();

        for (int i = 0; i < planes.length; i++) {
            planes[i].flightID = UUID.randomUUID();
            System.out.println("Flight ID Plane" + (i + 1) + " = " + planes[i].flightID);
        }



        System.out.println("--------------------------------------------------");



        for (int i = 0; i < planes.length; i++) {
            planes[i].maxPassengers = random.nextInt(100, 201);
            System.out.println("Мax Passengers Plane" + (i + 1) + " = " + planes[i].maxPassengers);
        }


        System.out.println("--------------------------------------------------");




        for (int i = 0; i < planes.length; i++) {
            planes[i].currentAmount = random.nextInt(0, planes[i].maxPassengers + 1);
            System.out.println("Сurrent Amount Plane" + (i + 1) + " = " + planes[i].currentAmount);
        }



        System.out.println("--------------------------------------------------");

        for (int i = 0; i < planes.length; i++) {
            System.out.println("Seats are available Plane" + (i + 1) + " = " + planes[i].freeSeats());
        }


        System.out.println("--------------------------------------------------");


        int task3 = 0;
        for (int i = 0; i < planes.length; i++) {
            if (planes[i].currentAmount <= planes[i].maxPassengers / 2) {
                task3++;

            }

        }
        System.out.println("number of planes with half or less seats taken is - " + task3);



    }
}
