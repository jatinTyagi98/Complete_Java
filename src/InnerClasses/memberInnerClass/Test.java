package InnerClasses.memberInnerClass;

public class Test {
    public static void main(String ...args) {
        Car car = new Car("Thar");
        Car.Engine engine = car.new Engine();
        engine.stop();
        engine.start();
        engine.start();
        engine.stop();
    }
}
