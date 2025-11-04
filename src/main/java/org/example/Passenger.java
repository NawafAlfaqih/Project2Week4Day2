package org.example;

public abstract class Passenger {

    private String name;
    private String ID;
    private Car reservedCar;
    private double tripCost;

    public Passenger() {}

    public Passenger(String name, String ID, Car reservedCar, double tripCost) {
        this.name = name;
        this.ID = ID;
        this.reservedCar = reservedCar;
        this.tripCost = tripCost;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public Car getReservedCar() {
        return reservedCar;
    }

    public void setReservedCar(Car reservedCar) {
        this.reservedCar = reservedCar;
    }

    public double getTripCost() {
        return tripCost;
    }

    public void setTripCost(double tripCost) {
        this.tripCost = tripCost;
    }

    public abstract void reserve(Car car); //reserve and compute trip cost

    public void displayInfo() {
        System.out.println("======= Passenger Information =======");
        System.out.println("Passenger Name: "+ getName());
        System.out.println("Passenger ID  : "+ getID());
        try {
            System.out.println("Car Code      : " + getReservedCar().getCode());
            System.out.println("Route Price   : " + getReservedCar().getRoute().getTripPrice());
        } catch (RuntimeException e) {
            System.out.println("Car Code      : No Reservation");
            System.out.println("Route Price   : No Reservation");
        }
        System.out.println();
    }
}
