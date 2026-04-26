/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jurnal8;

/**
 *
 * @author USER
 */
public class Van extends Vehicle{
    private double hourlyRate;
    private int hourUsed;

    public Van(String plateNumber, double capacity, double hourlyRate, int hourUsed) {
        super(plateNumber, capacity);
        this.hourlyRate = hourlyRate;
        this.hourUsed = hourUsed;
    }

    @Override
    public double calculateOperationalCost() {
        return hourlyRate * hourUsed;
    }
}
