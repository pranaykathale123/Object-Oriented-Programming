package oops.encapsulation;

public class EncapsulationDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Rahul");
        s1.setAge(21);
        System.out.println(s1.getName() + " is " + s1.getAge() + " years old.");
    }
}
