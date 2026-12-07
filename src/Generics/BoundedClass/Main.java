package Generics.BoundedClass;

interface Printable {
    void print();
}

class MyNumber extends Number implements Printable {
    private final int value;

    public MyNumber(int value){
        this.value = value;
    }

    @Override
    public void print() {
        System.out.println("My number is " + value);
    }

    @Override
    public int intValue() {
        return value;
    }

    @Override
    public long longValue() {
        return value;
    }

    @Override
    public float floatValue() {
        return value;
    }

    @Override
    public double doubleValue() {
        return value;
    }
}

class Dabba<T extends Number & Printable> {
    private T item;

    public Dabba(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }

    public void setItem(T item) {
        this.item = item;
    }

    public void display() {
        item.print();
    }
}

public class Main {
    public static void main(String[] args) {
        MyNumber myNumber = new MyNumber(99);
        Dabba<MyNumber> dabba = new Dabba<>(myNumber);
        dabba.display();

    }
}
