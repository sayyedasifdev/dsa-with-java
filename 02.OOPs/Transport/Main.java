package Transport;

public class Main {
    public static void main(String[] args) {
        Car c = new Car("bugati", "800", 4, 5, "Automatic");
        c.startEngine();
        c.startAC();
        c.stopEngine();
    }
}
