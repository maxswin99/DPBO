/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jurnal8;

public class VehicleTest {
 public static void main(String[] args) {
 Vehicle[] vehicles = {
 new Truck("B1234CD", 10000, 0.2, 500),
 new Van("D5678EF", 2000, 10.0, 15),
 new Motorcycle ("D2637CK", 100, 10.3, 12),
 new HeavyDutyTruck ("D11623KU", 300, 10.5, 13)
 };
 for (Vehicle vehicle : vehicles) {
 vehicle.displayInfo(); // Polymorphism dan dynamic binding digunakan di sini
 }
 }
}