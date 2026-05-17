package OOPS.interfaces.car;

public class media_car implements media{
    @Override
    public void start() {
        System.out.println("start media like a normal car");
    }

    @Override
    public void stop() {
        System.out.println("stop media like a normal car");
    }
}
