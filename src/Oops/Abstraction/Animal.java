package Oops.Abstraction;

public abstract class Animal {

    private int age;
    private String name;
    private boolean hasSuperPowers;

    protected Animal() {
        this.hasSuperPowers = false;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    protected abstract void sayHello();
    //this is an abstract method, where we just initalise
    // a func without a body and use it other in other child class and give a body or definition
    //according to that class.

    //we made this as protected because
    // if we don't want it to get access and
    // only classes which extends the Animal class can use this method
    // then we use 'protected' access modifier

    //We can't have an abstract method in a normal class
    //,but we can have normal methods in an abstract class
}
