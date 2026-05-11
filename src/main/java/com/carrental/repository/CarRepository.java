package com.carrental.repository;

import com.carrental.model.Car;
import com.carrental.model.CarType;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CarRepository {

    private List<Car> cars = new ArrayList<>();

    public void addCar(Car car) {
        cars.add(car);
    }

    public List<Car> getCarsByType(CarType type) {

        return cars.stream().filter(car -> car.getType() == type).collect(Collectors.toList());
    }
}