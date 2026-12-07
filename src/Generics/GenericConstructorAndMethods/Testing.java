package Generics.GenericConstructorAndMethods;

public class Testing {
    public static void main(String[] args) {
        Integer[] intArray = {1,2,3,4,5};
        String[] strArray = {"Hello", "World"};

        printArray(intArray);
        printArray(strArray);
        display(24);
        display("Abey OO");

    }

    public static <T> void display(T element) {
        System.out.println("Generic Value is " + element); // this is generic method, it will be called when any type besides integer is passed
    }

    public static void display(Integer element) {
        System.out.println("Integer value is " + element); // this will be called only when integer value will be passed.
        // We are doing method overloading here
    }

    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
