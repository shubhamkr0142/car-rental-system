package com.carrental.service;

import com.carrental.exception.CarNotAvailableException;
import com.carrental.exception.InvalidBookingException;
import com.carrental.model.Car;
import com.carrental.model.CarType;
import com.carrental.model.Reservation;
import com.carrental.repository.CarRepository;
import com.carrental.repository.ReservationRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class CarRentalService {

    private final CarRepository carRepository;
    private final ReservationRepository reservationRepository;

    public CarRentalService(CarRepository carRepository, ReservationRepository reservationRepository) {
        this.carRepository = carRepository;
        this.reservationRepository = reservationRepository;
    }

    public Reservation bookCar(CarType type, LocalDateTime startDate, int numberOfDays) {

        if (numberOfDays <= 0) {
            throw new InvalidBookingException("Booking days must be greater than 0");
        }

        LocalDateTime endDate = startDate.plusDays(numberOfDays);

        List<Car> availableCars = carRepository.getCarsByType(type);

        for (Car car : availableCars) {

            boolean isAvailable = true;

            for (Reservation reservation : reservationRepository.getAllReservations()) {

                if (reservation.getCar().equals(car) && reservation.overlaps(startDate, endDate)) {
                    isAvailable = false;
                    break;
                }
            }

            if (isAvailable) {

                Reservation reservation = new Reservation(UUID.randomUUID().toString(), car, startDate, endDate);

                reservationRepository.saveReservation(reservation);

                return reservation;
            }
        }
        throw new CarNotAvailableException("No car available for selected dates");
    }
}