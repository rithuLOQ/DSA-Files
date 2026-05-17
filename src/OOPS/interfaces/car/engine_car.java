package OOPS.interfaces.car;

public class engine_car implements engine{
    @Override
    public void start() {
        System.out.println("start engine like a normal car");
    }

    @Override
    public void stop() {
        System.out.println("stop engine like a normal car");
    }

    @Override
    public void acc() {
        System.out.println("accelerate engine like a normal car");
    }
}
