package Oops.Abstraction;

public class Cat extends Animal {
    private String breed;

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    @Override
    public void sayHello() {
        System.out.println("meow meow meow");
    }
}
