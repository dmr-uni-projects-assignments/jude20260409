/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jude20260409;

/**
 *
 * @author sph
 */
class Jeep extends Vehicle implements LandVehicle {

    private int numWheels;

    public Jeep(String name, int maxPassengers, double maxSpeed, int numWheels) {
        super(name, maxPassengers, maxSpeed);
        this.numWheels = numWheels;
    }

    public int getNumWheels() {
        return numWheels;
    }

    public void drive() {
        System.out.println("jeep drive called");
    }

    public void soundHorn() {
        System.out.println("jeep soundhorn called");
    }
}
