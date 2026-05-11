package com.carrental.model;

public class Car {

    private String id;
    private CarType type;

    public Car(String id, CarType type) {
        this.id = id;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public CarType getType() {
        return type;
    }
    @Override
    public String toString() {
        return "Car{" +
                "id='" + id + '\'' +
                ", type=" + type +
                '}';
    }
}