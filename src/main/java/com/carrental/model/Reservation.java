package com.carrental.model;

import java.time.LocalDateTime;

public class Reservation {

    private String reservationId;
    private Car car;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public Reservation(String reservationId,
                       Car car,
                       LocalDateTime startDate,
                       LocalDateTime endDate) {

        this.reservationId = reservationId;
        this.car = car;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Car getCar() {
        return car;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public boolean overlaps(LocalDateTime start, LocalDateTime end) {
        return start.isBefore(this.endDate) && end.isAfter(this.startDate);
    }
    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId='" + reservationId + '\'' +
                ", car=" + car.getId() +
                ", type=" + car.getType() +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }
}