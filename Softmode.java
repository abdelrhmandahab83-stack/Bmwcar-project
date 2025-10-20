package Car;

public class Softmode extends Bmwcar {

    public Softmode(int speed, int weight, String model) {
        super(speed, weight, model);
    }

    @Override
    public void accelerate(int amount) {
        speed += amount / 3;
        System.out.println(" Car.Softmode: Gentle acceleration to save fuel.");
        if (speed > 90) {
            speed = 90;
            System.out.println(" Car.Softmode: Speed capped at 90 km/h to save fuel.");
        }
    }

    @Override
    public void brake(int amount) {
        speed -= amount / 2;
        if (speed < 0) speed = 0;
        System.out.println(" Car.Softmode: Regenerative braking activated.");
    }

    @Override
    public void startMotor() {
        super.startMotor();
        System.out.println("Car.Softmode started efficiently (Car.Softmode).");
    }
}

