

package com.mycompany.multiple;

class Vehicle{
    Vehicle(){
        System.out.println("This is a vehicle");
    }
}

class Car extends Vehicle{
    Car(){
        System.out.println("This is a Car");
    }
}

class Bus extends Vehicle{
    Bus(){
        System.out.println("This is a Bus");
    }
}

public class Multiple {

    public static void main(String[] args) {
        Car obj1 = new Car();
        Bus obj2 = new Bus();
    }
}
