/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jurnal8;

/**
 *
 * @author andre
 */
public class Motorcycle extends Vehicle {
    private double fuelConsumtion;
    private double distance;

    public Motorcycle(String plateNumber, double capacity, double fuelConsumtion, double distance) {
        super(plateNumber, capacity);
        this.fuelConsumtion = fuelConsumtion;
        this.distance = distance;
    }
    
    @Override
    public double calculateOperationalCost() {
        return fuelConsumtion * distance * 1.5;
    }
}
