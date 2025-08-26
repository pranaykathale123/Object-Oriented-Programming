package oops.polymorphism.overriding;

public class Car extends Vehicle {
    @Override
    void run() {
        System.out.println("Car is running fast...");
    }
}
