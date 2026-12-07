package Oops.Inheritance;

public class Parent extends GrandParent {
    public Parent(String name) {
        super(name);
        System.out.println("Parent Constructor Called");
    }

    public void parentMethod() {
       getName();
    }
}
