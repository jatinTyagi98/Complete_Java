package Generics.Basics;

public class Box<T> {

    private T value;

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }




//    private Object value;
//
//    public Object getValue() {
//        return value;
//    }
//
//    public void setValue(Object value) {
//        this.value = value;
//    } This is how we used to write but this not type safe as in Main class
//    we were able to assign it to String type and no error occurred during compile time
}
