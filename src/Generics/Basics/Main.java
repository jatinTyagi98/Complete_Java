package Generics.Basics;

public class Main {
    public static void main() {
        Box<Integer> box  = new Box<>();
        box.setValue(1);
        int i = box.getValue();
//        String i = (String) box.getValue(); This will now throw error on compile time
        System.out.println(i);


    }
}
