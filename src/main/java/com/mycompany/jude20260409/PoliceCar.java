/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jude20260409;

/**
 *
 * @author sph
 */
class PoliceCar extends Vehicle
        implements LandVehicle, Emergency {

    private int numWheels;
    private String department;

    public PoliceCar(String name, int maxPassengers, double maxSpeed, int numWheels, String department) {
        super(name, maxPassengers, maxSpeed);
        this.numWheels = numWheels;
        this.department = department;
    }

    public int getNumWheels() {
        return numWheels;
    }

    public void drive() {
        System.out.println("policecar drive called");
    }

    public void soundSiren() {
        System.out.println("policecar soundsiren called");
    }

    public void callBackup() {
        System.out.println("policecar callbackup called");
    }
}
