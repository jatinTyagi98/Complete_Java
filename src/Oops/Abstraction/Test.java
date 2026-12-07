package Oops.Abstraction;

public class Test {
    public static void main(String[] args) {
        Animal tuffy = new Dog(); //We can take ref of abstract class
        //Animal animal = new Animal() -> we can't do this because abstract class might have just the method declaration not body
        tuffy.sayHello();
    }
}
