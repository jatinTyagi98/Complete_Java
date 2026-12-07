package Oops.Polymorphism.compileTimePoly;

public class Calculator {
    public int add(int a, int b) {
        return a+b;
    }

    public int add(int a, int b, int c) {
        return a+b+c;
    }

    public double add(double a, double b) {
        return a+b;
    }
}

//This is called compile time polymorphism, in which methods with same name
//but different signatures got decided on compile time which one to use
//depending upon how they are called, we also know this as method overloading
