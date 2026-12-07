package Oops.Polymorphism.runTimePoly;

public class test {

    public static void main(String[] args) {
        Animal bob = new Dog(); //upcasting
        bob.sayHello();

        Animal marley = new Cat();
        marley.sayHello();

        Dog bully = (Dog)bob; //downCasting
        bully.sayBye();

    }
}
