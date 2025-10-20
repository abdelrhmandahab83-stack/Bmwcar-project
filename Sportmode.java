package Car;

public class Sportmode extends Bmwcar {

    public Sportmode(int speed, int weight, String model) {
        super(speed, weight, model);
    }

    @Override
    public void accelerate(int amount) {
        speed += amount * 2;
        if (speed > 120) {
            System.out.println("⚠️ Sport mode: Stability increased at high speed!");
        }
    }

    @Override
    public void brake(int amount) {
        super.brake(amount);
    }

    @Override
    public void startMotor() {
        super.startMotor();
    }
}
