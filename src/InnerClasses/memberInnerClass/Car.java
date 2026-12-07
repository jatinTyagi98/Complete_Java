package InnerClasses.memberInnerClass;

public class Car {

    private String modelName;
    private Boolean isEngineOn;

    public Car(String name) {
        this.modelName = name;
        this.isEngineOn = false;
    }

    class Engine {
        public void start() {
            if(!isEngineOn) {
                isEngineOn = true;
                System.out.println(modelName + " is starting");
            } else {
                System.out.println(modelName + " is already running");
            }
        }

        public void stop() {
            if(isEngineOn) {
                isEngineOn = false;
                System.out.println(modelName + " is stopped");
            } else {
                System.out.println(modelName + " is already stopped");
            }
        }
    }


}
