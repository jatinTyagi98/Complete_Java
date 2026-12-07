package Oops.Polymorphism.compileTimePoly;

public class test {

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println(calc.add(5,6));
        System.out.println(calc.add(5,6, 7));
        System.out.println(calc.add(5.5,6.1));

    }
}
