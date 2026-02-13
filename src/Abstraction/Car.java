package Abstraction;

public class Car extends Vehicle{
    @Override
    void accelrate() {
        System.out.println("car accelrated");
    }

    @Override
    void applyBreak() {
        System.out.println(" breaks applied");
    }
}
