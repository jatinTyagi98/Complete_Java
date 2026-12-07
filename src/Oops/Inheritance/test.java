package Oops.Inheritance;

public class test {
    public static void main(String[] args) {
        Child child = new Child("Mohan");
        child.getName();

        Parent parent = new Parent("Jag Mohan");
//        parent.parentMethod();
    }

//    This is an example of hierarchical inheritance
//    First when we create child object then super is called first
//    and parents properties got loaded
//    but before that parent's  super is called and grandparent's properties are loaded
//            so grandparent's constructor will be called first hence
//    My name is:Mohan - this gets printed first
//    then:
//     Grandparent Constructor Called
//    Parent Constructor Called
//    Children is called
//    and then child's constructor statement will be called so
//    Mohan gets printed;
//    And then we initialize Parents new instance so
//    in the same way this got printed
//    My name is:Jag Mohan
//    Grandparent's Constructor Called
//    Parent Constructor Called
}
