
package com.mycompany.mult_level;

class Vehicle{
    Vehicle(){
        System.out.println("This is vehicle");
    }
}

class FourWheeler extends Vehicle{
   FourWheeler(){
       System.out.println("4 wheeeler vehicles");
   }
}

class Car extends FourWheeler{
    Car(){
        System.out.println("This 4 wheeler vehicle is a car");
    }
}

public class Mult_level {

    public static void main(String[] args) {
        Car obj = new Car();
    }
}
