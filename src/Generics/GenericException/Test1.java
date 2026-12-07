package Generics.GenericException;

public class Test1 {
    public static void main(String []args) {
        try {
            throw new MyException(123);
        } catch(MyException e) {
            System.out.println("Caught Exception" + e.getMessage());
        }

        try {
            throw new MyException("Hello");
        } catch(MyException e) {
            System.out.println("Caught Exception" + e.getMessage());
        }
    }

}

class MyException extends Exception{
    public <T> MyException(T value) {
        super("Exception occured, related to value: " + value.toString() + " of type " + value.getClass().getName());
    }
}
