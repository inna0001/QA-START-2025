package org.prog;

import java.util.UUID;

public class Plane {

    public UUID flightID;
    public int currentAmount;
    public int maxPassengers;

    public int freeSeats() {
        return maxPassengers - currentAmount;
    }
}
