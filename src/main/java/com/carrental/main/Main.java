package com.carrental.main;

import com.carrental.model.Car;
import com.carrental.model.CarType;
import com.carrental.model.Reservation;
import com.carrental.repository.CarRepository;
import com.carrental.repository.ReservationRepository;
import com.carrental.service.CarRentalService;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        CarRepository carRepository = new CarRepository();

        ReservationRepository reservationRepository = new ReservationRepository();

        carRepository.addCar(new Car("C1", CarType.SEDAN));

        carRepository.addCar(new Car("C2", CarType.SUV));

        CarRentalService service = new CarRentalService(carRepository, reservationRepository);

        Reservation result = service.bookCar(CarType.SEDAN, LocalDateTime.now(), 2);

        System.out.println(result);
    }
}