/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jude20260409;

/**
 *
 * @author sph
 */
class Hovercraft extends Vehicle
        implements LandVehicle, SeaVessel {

    private int numWheels;
    private double displacement;

    public Hovercraft(String name, int maxPassengers, double maxSpeed, int numWheels, double displacement) {
        super(name, maxPassengers, maxSpeed);
        this.numWheels = numWheels;
        this.displacement = displacement;
    }

    public int getNumWheels() {
        return numWheels;
    }

    public void drive() {
        System.out.println("hovercraft drive called");
    }

    public double getDisplacement() {
        return displacement;
    }

    public void launch() {
        System.out.println("hovercraft launch called");
    }

    public void enterLand() {
        System.out.println("hovercarft enterland called");
    }

    public void enterSea() {
        System.out.println("hovercraft entersea called");
    }
}
