
package org.prog.session6;

import org.testng.annotations.Test;
import java.util.*;

public class TestNGHomeWork {

    @Test
    public void carsTest() {

        Map<String, List<UsersCarsvalues>> map = new HashMap<>();

        map.put("Oleh", new ArrayList<>());
        map.put("Max", new ArrayList<>());
        map.put("Nick", new ArrayList<>());

        UsersCarsvalues carOleh1 = new UsersCarsvalues();
        carOleh1.model = "Golf";

        UsersCarsvalues carOleh2 = new UsersCarsvalues();
        carOleh2.model = "BMW";

        UsersCarsvalues carMax1 = new UsersCarsvalues();
        carMax1.model = "Audi";

        UsersCarsvalues carNick1 = new UsersCarsvalues();
        carNick1.model = "Mazda";

        UsersCarsvalues carNick2 = new UsersCarsvalues();
        carNick2.model = "POLO";

        UsersCarsvalues carNick3 = new UsersCarsvalues();
        carNick3.model = "Porsh";

        map.get("Oleh").add(carOleh1);
        map.get("Oleh").add(carOleh2);
        map.get("Max").add(carMax1);
        map.get("Nick").add(carNick1);
        map.get("Nick").add(carNick2);
        map.get("Nick").add(carNick3);

        List<UsersCarsvalues> list1 = map.get("Oleh");
        List<UsersCarsvalues> list2 = map.get("Max");
        List<UsersCarsvalues> list3 = map.get("Nick");

        for (UsersCarsvalues car : list1) {
            System.out.println("Oleh has " + car.model);
        }

        for (UsersCarsvalues car : list2) {
            System.out.println("Max has " + car.model);
        }

        for (UsersCarsvalues car : list3) {
            System.out.println("Nick has " + car.model);
        }

        for (int i = 0; i < list1.size(); i++) {
            list1.get(i).color = randomColor();
            System.out.println(list1.get(i).color);
        }

        for (int i = 0; i < list2.size(); i++) {
            list2.get(i).color = randomColor();
            System.out.println(list2.get(i).color);
        }

        for (int i = 0; i < list3.size(); i++) {
            list3.get(i).color = randomColor();
            System.out.println(list3.get(i).color);
        }
    }

    public String randomColor() {
        Random random = new Random();

        return switch (random.nextInt(5)) {
            case 0 -> "red";
            case 1 -> "green";
            case 2 -> "blue";
            case 3 -> "yellow";
            case 4 -> "pink";
            default -> "black";
        };
    }
}
