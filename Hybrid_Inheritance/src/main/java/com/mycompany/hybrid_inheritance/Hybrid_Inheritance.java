package com.mycompany.hybrid_inheritance;

class Vehicle{
    void vehicleinfo(){
        System.out.println("This is a vehicle!");
    }
}

interface Fare{
    default void fareinfo(){
        System.out.println("Fare information!");
    }
}

class Car extends Vehicle{
    void carinfo(){
        System.out.println("This is a car");
    }
}

class Bus extends Vehicle implements Fare{
    void businfo(){
        System.out.println("This is bus ,boom boom");
    }
}

public class Hybrid_Inheritance {

    public static void main(String[] args) {
        Car c = new Car();
        c.vehicleinfo();//This function is inherited from vehicle ,so we can see a single inheritance
        c.carinfo();//This function is specific to car
        
        Bus b = new Bus();
        b.vehicleinfo();//Inherited from Vehicle 
        b.businfo();///specific to bus
        b.fareinfo();//implemented from fare interface 
        
    }
}
