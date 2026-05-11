package com.carrental.service;

import com.carrental.exception.CarNotAvailableException;
import com.carrental.exception.InvalidBookingException;
import com.carrental.model.Car;
import com.carrental.model.CarType;
import com.carrental.model.Reservation;
import com.carrental.repository.CarRepository;
import com.carrental.repository.ReservationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CarRentalServiceTest {

    private CarRepository carRepository;
    private ReservationRepository reservationRepository;
    private CarRentalService service;
    private LocalDateTime start;

    @BeforeEach
    void setUp() {
        carRepository = new CarRepository();
        reservationRepository = new ReservationRepository();
        service = new CarRentalService(carRepository, reservationRepository);
        start = LocalDateTime.of(2026, 5, 10, 10, 0);
    }

    @Test
    void shouldBookCarSuccessfully() {
        carRepository.addCar(new Car("C1", CarType.SEDAN));

        Reservation result = service.bookCar(CarType.SEDAN, start, 2);

        assertNotNull(result);
        assertEquals("C1", result.getCar().getId());
        assertEquals(CarType.SEDAN, result.getCar().getType());
        assertEquals(1, reservationRepository.getAllReservations().size());
    }

    @Test
    void shouldThrowExceptionWhenNoCarAvailable() {
        assertThrows(CarNotAvailableException.class,
                () -> service.bookCar(CarType.SEDAN, start, 2));
    }

    @Test
    void shouldNotAllowOverlappingBookingForSameCar() {
        carRepository.addCar(new Car("C1", CarType.SEDAN));

        service.bookCar(CarType.SEDAN, start, 2);

        assertThrows(CarNotAvailableException.class,
                () -> service.bookCar(CarType.SEDAN, start.plusDays(1), 2));
    }

    @Test
    void shouldAllowNonOverlappingBookingForSameCar() {
        carRepository.addCar(new Car("C1", CarType.SEDAN));

        service.bookCar(CarType.SEDAN, start, 2);

        Reservation result = service.bookCar(CarType.SEDAN, start.plusDays(2), 2);

        assertNotNull(result);
        assertEquals("C1", result.getCar().getId());
        assertEquals(2, reservationRepository.getAllReservations().size());
    }

    @Test
    void shouldBookSecondCarWhenFirstCarIsUnavailable() {
        carRepository.addCar(new Car("C1", CarType.SEDAN));
        carRepository.addCar(new Car("C2", CarType.SEDAN));

        service.bookCar(CarType.SEDAN, start, 2);

        Reservation result = service.bookCar(CarType.SEDAN, start.plusDays(1), 2);

        assertNotNull(result);
        assertEquals("C2", result.getCar().getId());
        assertEquals(2, reservationRepository.getAllReservations().size());
    }

    @Test
    void shouldThrowExceptionForInvalidBookingDays() {
        carRepository.addCar(new Car("C1", CarType.SEDAN));

        assertThrows(InvalidBookingException.class,
                () -> service.bookCar(CarType.SEDAN, start, 0));
    }
    @Test
    void shouldAllowBackToBackBookingForSameCar() {

        carRepository.addCar(new Car("C1", CarType.SEDAN));

        service.bookCar(CarType.SEDAN, start, 2);

        Reservation secondReservation =
                service.bookCar(CarType.SEDAN, start.plusDays(2), 2);

        assertNotNull(secondReservation);

        assertEquals(2,
                reservationRepository.getAllReservations().size());
    }
}