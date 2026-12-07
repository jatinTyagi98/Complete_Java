package Generics.DoubleType;

public class Test {
    public static void main(String[] args) {
        Person<String, Integer> person = new Person<>("Jatin", 28);

        System.out.println("Myself " + person.getKey() + " and I am " + person.getValue() + " years young ");

    }
}
