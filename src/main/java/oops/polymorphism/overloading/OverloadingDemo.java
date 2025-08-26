package oops.polymorphism.overloading;

public class OverloadingDemo {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(10, 20));
        System.out.println(c.add(5.5, 6.5));
    }
}
