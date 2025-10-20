package Car;

public class Main {
    public static void main(String[] args) {

        // 🏎️ Sport Mode
        Sportmode sportCar = new Sportmode(0, 1500, "BMW M5");
        System.out.println("\n=== SPORT MODE ===");
        sportCar.startMotor();
        sportCar.accelerate(50);
        sportCar.status();
        sportCar.accelerate(60);
        sportCar.status();
        sportCar.brake(30);
        sportCar.status();

        // 🚗 Comfort Mode
        Comfortmode comfortCar = new Comfortmode(0, 1500, "BMW 530i");
        System.out.println("\n=== COMFORT MODE ===");
        comfortCar.startMotor();
        comfortCar.accelerate(50);
        comfortCar.status();
        comfortCar.brake(20);
        comfortCar.status();

        // 🌱 Eco Mode
        Softmode ecoCar = new Softmode(0, 1500, "BMW i4");
        System.out.println("\n=== ECO MODE ===");
        ecoCar.startMotor();
        ecoCar.accelerate(100);
        ecoCar.status();
        ecoCar.brake(40);
        ecoCar.status();
    }
}

