package OOPS.interfaces.car;

public class Main {
    public static void main(String[] args) {
        engine_car aria_engine=new engine_car();
        brake_car aria_brake=new brake_car();
        media_car aria_media=new media_car();
        aria_engine.start();
        aria_media.start();

    }
}
