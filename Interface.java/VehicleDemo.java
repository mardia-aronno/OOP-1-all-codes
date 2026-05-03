interface Drivable {
 void start();
 void stop();

 default void describe() {
 System.out.println("This is a drivable vehicle.");
 }
 }

// ---------- ABSTRACTION ----------
 abstract class Vehicle implements Drivable {

 // ---------- ENCAPSULATION ----------
 private String brand;

 public Vehicle(String brand) {
 System.out.println("Vehicle constructor called");
 this.brand = brand;
 }

 abstract double calculateFuelEfficiency();

 @Override
 public abstract String toString();

 public String getBrand() { return brand; }
 public void setBrand(String brand) { this.brand = brand; }
 }

// ---------- INHERITANCE ----------
 class Car extends Vehicle {

 private double distanceTravelled;
 private double fuelConsumed;

 public Car(String brand, double distanceTravelled, double fuelConsumed) {
 super(brand);
 System.out.println("Car constructor called");
 this.distanceTravelled = distanceTravelled;
 this.fuelConsumed = fuelConsumed;
 }

 public double getDistanceTravelled() { return distanceTravelled; }
 public void setDistanceTravelled(double d) { this.distanceTravelled = d; }
 public double getFuelConsumed() { return fuelConsumed; }
 public void setFuelConsumed(double f) { this.fuelConsumed = f; }

 // ---------- POLYMORPHISM ----------
 @Override
 double calculateFuelEfficiency() {
 return distanceTravelled / fuelConsumed;
 }

 @Override
 public String toString() {
 return "Car brand is " + getBrand()
 + " and fuel efficiency is: "
 + calculateFuelEfficiency() + " km/l";
 }

 @Override
 public void start() {
 System.out.println("Car " + getBrand() + " engine started.");
 }

 @Override
 public void stop() {
 System.out.println("Car " + getBrand() + " engine stopped.");
 }
 }

class Motorcycle extends Vehicle {

 private int engineCapacity;
 private double mileage;

 public Motorcycle(String brand, int engineCapacity, double mileage) {
 super(brand);
 System.out.println("Motorcycle constructor called");
 this.engineCapacity = engineCapacity;
 this.mileage = mileage;
 }

 public int getEngineCapacity() { return engineCapacity; }
 public void setEngineCapacity(int e) { this.engineCapacity = e; }
 public double getMileage() { return mileage; }
 public void setMileage(double m) { this.mileage = m; }

 @Override
 double calculateFuelEfficiency() {
 return mileage;
 }

 @Override
 public String toString() {
 return "Motorcycle brand is " + getBrand()
 + " and fuel efficiency is: "
 + calculateFuelEfficiency() + " km/l";
 }

 @Override
 public void start() {
 System.out.println("Motorcycle " + getBrand() + " engine started.");
 }

 @Override
 public void stop() {
 System.out.println("Motorcycle " + getBrand() + " engine stopped.");
 }
 }

// ---------- DRIVER CLASS ----------
 public class VehicleDemo {
 public static void main(String[] args) {

 Vehicle v1 = new Car("Toyota", 500, 40);
 Vehicle v2 = new Motorcycle("Yamaha", 150, 45.5);

 System.out.println(v1.toString());
 System.out.println(v2.toString());

 v1.start();
 v1.stop();
 v2.start();
 v2.stop();

 v1.describe();

 v2.setBrand("Honda");
 System.out.println("Updated: " + v2.toString());
 }
 }