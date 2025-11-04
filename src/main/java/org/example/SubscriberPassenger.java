package org.example;

public class SubscriberPassenger extends Passenger {

    public static final double SUBSCRIBER_DISCOUNT = 0.5; //50% discount

    public SubscriberPassenger() {
    }

    public SubscriberPassenger(String name, String ID) {
        super(name, ID, null, 0);

    }

    @Override
    public void reserve(Car car) throws RuntimeException{

        if(car.getMaxCapacity() <= 0)
            throw new RuntimeException("Capacity is full...");

        double discountAmount = 0;

        discountAmount = car.getRoute().getTripPrice() * SUBSCRIBER_DISCOUNT;

        setTripCost(car.getRoute().getTripPrice() - discountAmount);
        setReservedCar(car);
    }

    @Override
    public void displayInfo() {
        System.out.println("======= Passenger Information =======");
        System.out.println("Status         : Subscriber");
        System.out.println("Passenger Name : "+ getName());
        System.out.println("Passenger ID   : "+ getID());
        try {
            System.out.println("Car Code       : " + getReservedCar().getCode());
            System.out.println("Route Price    : " + getTripCost());
        } catch (RuntimeException e) {
            System.out.println("Car Code       : No Reservation");
            System.out.println("Route Price    : No Reservation");
        }
        System.out.println();
    }
}
