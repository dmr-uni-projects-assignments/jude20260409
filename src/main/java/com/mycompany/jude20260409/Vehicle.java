/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jude20260409;

/**
 *
 * @author sph
 */
abstract class Vehicle {

    protected String name;
    protected int maxPassengers;
    protected double maxSpeed;

    public Vehicle(String name, int maxPassengers, double maxSpeed) {
        this.name = name;
        this.maxPassengers = maxPassengers;
        this.maxSpeed = maxSpeed;
    }

    public void displayInfo() {
        System.out.println(name + ", passengers: " + maxPassengers + ", maxSpeed: " + maxSpeed);
    }
}
