package oops.polymorphism.overriding;

public class OverridingDemo {
    public static void main(String[] args) {
        Vehicle v = new Car(); // Upcasting
        //Car c = new Vehicle();
        v.run();  // Calls overridden method
    }
}
