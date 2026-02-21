package interfaces;

public class NiceCar {
    private Engine engine;

    public NiceCar() {
        engine = new PowerEngine();
    }
    public NiceCar(Engine engine) {
        this.engine = engine;
    }
    public void start() {
        engine.start();
    }
//    if this "engine" that is initialised is PowerEngine it will call start() method in PowerEngine class
//    if "engine" that is initialised is ElectricEngine it will call start() method in ElectricEngine class
    public void stop() {
        engine.stop();
    }

    private Media player = new CDPlayer();
    public void startMusic() {
        player.start();
    }

    public void stopMusic() {
        player.stop();
    }

    public void upgradeEngine(Engine engine) {
        this.engine = engine;
    }

    public static void main(String[] args) {

//        parent type ref. var. and child type obj.
        Engine engine1 = new PowerEngine();
        engine1.start(); // power engine starts
//        System.out.println(engine1.message); // error : you cant access the prop. of child from parent ref. var.

//        child ref. var. and child obj.
        PowerEngine engine2 = new PowerEngine();
        engine2.start(); // power engine starts
        System.out.println(engine2.message); // i'm a power engine field

        NiceCar nicecar = new NiceCar();
        nicecar.start(); // power engine starts
        nicecar.startMusic(); // music start

        ElectricEngine elecEng = new ElectricEngine();
        nicecar.upgradeEngine(elecEng);
        nicecar.start();

    }
}
