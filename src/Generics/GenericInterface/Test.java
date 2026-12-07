package Generics.GenericInterface;

public class Test extends GenericContainer{
    public static void main(String[] args) {
        GenericContainer<String> container = new GenericContainer<>();
        container.add("Hello My name is Jatin");
        System.out.println(container.get());
    }

}
