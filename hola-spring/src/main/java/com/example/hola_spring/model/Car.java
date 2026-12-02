package com.example.hola_spring.model;

public class Car {
    private int wheels;
    private String model;

    public Car(int wheels, String model) {
        this.wheels = wheels;
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public int getWheels() {
        return wheels;
    }
}
