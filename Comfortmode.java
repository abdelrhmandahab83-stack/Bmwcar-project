package Car;

public class Comfortmode extends Bmwcar {

    public Comfortmode(int speed, int weight, String model) {
        super(speed, weight, model);
    }

    @Override
    public void accelerate(int amount) {

        speed += amount / 2;
        System.out.println("🚗 Comfort mode: Smooth acceleration...");

        if (speed > 100) {
            System.out.println("🌙 Comfort mode: Maintaining stable and smooth ride.");
        }
    }

    @Override
    public void brake(int amount) {
        speed -= amount / 2;
        if (speed < 0) speed = 0;
        System.out.println("🛑 Comfort mode: Gentle braking applied.");
    }

    @Override
    public void startMotor() {
        super.startMotor();
        System.out.println("🔈 Quiet engine start (Comfort mode).");
    }
}
