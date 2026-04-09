/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jude20260409;

/**
 *
 * @author sph
 */
class Frigate extends Vehicle implements SeaVessel {

    private double displacement;

    public Frigate(String name, int maxPassengers, double maxSpeed, double displacement) {
        super(name, maxPassengers, maxSpeed);
        this.displacement = displacement;
    }

    public double getDisplacement() {
        return displacement;
    }

    public void launch() {
        System.out.println("frigate launch called");
    }

    public void fireGun() {
        System.out.println("frigate firegun called");
    }
}
