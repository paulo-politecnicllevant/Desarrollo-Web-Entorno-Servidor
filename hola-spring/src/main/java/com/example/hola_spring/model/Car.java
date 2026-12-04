package com.example.hola_spring.model;

public class Car {
    private int id;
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setWheels(int wheels) {
        this.wheels = wheels;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
