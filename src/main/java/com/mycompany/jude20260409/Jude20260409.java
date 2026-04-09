/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.jude20260409;

/**
 *
 * @author sph
 */
import java.util.*;

public class Jude20260409 {

    public static void main(String[] args) {

        ArrayList<Vehicle> myList = new ArrayList<>();

        Jeep jeep = new Jeep("jeep car", 5, 180, 4);
        Frigate frigate = new Frigate("frigate thing", 200, 75, 5000);
        Hovercraft hovercraft = new Hovercraft("hovercraft boat", 10, 120, 0, 300);
        PoliceCar police = new PoliceCar("ford crown vic", 4, 220, 4, "street cop");

        myList.add(jeep);
        myList.add(frigate);
        myList.add(hovercraft);
        myList.add(police);

        for (Vehicle v : myList) {
            v.displayInfo();
        }

        police.soundSiren();
        police.callBackup();
    }
}
