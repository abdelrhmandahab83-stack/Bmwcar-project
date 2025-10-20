package Car;

import java.util.Scanner;

public class Bmwcar {
    Scanner input = new Scanner(System.in);
    int speed;
    int weight;
    String model = "3060ss";
    boolean motor;
    boolean light;
    boolean ac;  // التكييف

    public Bmwcar(int speed, int weight, String model) {
        this.speed = speed;
        this.weight = weight;
        this.model = model;
    }

    public void accelerate(int amount) {
        speed += amount;
        System.out.println("🚗 Accelerating... Current speed: " + speed + " km/h");
    }

    public void brake(int amount) {
        speed -= amount;
        if (speed < 0) speed = 0;
        System.out.println(" Braking... Current speed: " + speed + " km/h");
    }

    public void startMotor() {
        motor = true;
        light = true;
        ac = true;
        System.out.println(" Motor started. Lights and AC are ON.");
    }

    public void stopMotor() {
        motor = false;
        light = false;
        ac = false;
        speed = 0;
        System.out.println(" Motor stopped. Lights and AC are OFF.");
    }

    public void status() {
        System.out.println("Model: " + model);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Motor: " + (motor ? "ON" : "OFF"));
        System.out.println("Lights: " + (light ? "ON" : "OFF"));
        System.out.println("AC: " + (ac ? "ON" : "OFF"));
    }
}

