package org.example;

public class NonSubscriberPassenger extends Passenger{

    private boolean discountCoupon;
    public static final double DISCOUNT_AMOUNT = 0.1; // 10% discount

    public NonSubscriberPassenger() {}

    public NonSubscriberPassenger(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }

    public NonSubscriberPassenger(String name, String ID, boolean discountCoupon) {
        super(name, ID, null, 0);
        this.discountCoupon = discountCoupon;
    }

    public NonSubscriberPassenger(String name, String ID, Car reservedCar, double tripCost, boolean discountCoupon) {
        super(name, ID, reservedCar, tripCost);
        this.discountCoupon = discountCoupon;
    }

    public boolean isDiscountCoupon() {
        return discountCoupon;
    }

    public void setDiscountCoupon(boolean discountCoupon) {
        this.discountCoupon = discountCoupon;
    }

    @Override
    public void reserve(Car car) throws RuntimeException{

        if(car.getMaxCapacity() <= 0)
            throw new RuntimeException("Capacity is full...");

        double discountAmount = 0;

        if (isDiscountCoupon())
            discountAmount = car.getRoute().getTripPrice() * DISCOUNT_AMOUNT;

        setTripCost(car.getRoute().getTripPrice() - discountAmount);
        setReservedCar(car);

    }

    @Override
    public void displayInfo() {
        System.out.println("======= Passenger Information =======");
        System.out.println("Status         : Non-Subscriber");
        System.out.println("Discount Coupon: "+ isDiscountCoupon());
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
