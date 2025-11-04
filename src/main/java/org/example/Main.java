package org.example;

public class Main {
    public static void main(String[] args) {

        Route r1 = new Route("Al-Arid", "Tuwaiq Academy", 30);
        Route r2 = new Route("Al-Malqa", "Riyadh Park Mall", 50);

        Car c1 = new Car("DBU-4502", r1, 5);
        Car c2 = new Car("SNP-9074", r2, 0);

        Passenger[] passengers = new Passenger[10];
        SubscriberPassenger sp1 = new SubscriberPassenger("Ahmad", "1134458562");
        NonSubscriberPassenger sp2 = new NonSubscriberPassenger("Salem", "2514894298", true);

        passengers[0] = sp1;
        passengers[1] = sp2;
        try {
            passengers[0].reserve(c1);
            passengers[1].reserve(c2);
        } catch (RuntimeException e) {
            e.getMessage();
        }

        passengers[0].displayInfo();
        passengers[1].displayInfo();
    }
}