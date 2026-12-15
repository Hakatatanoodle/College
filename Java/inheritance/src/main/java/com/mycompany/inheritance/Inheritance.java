

package com.mycompany.inheritance;
//Super class
class Vehicle{
    Vehicle(){
        System.out.println("This is a vehicle");
    }
}

//Subclass
class Car extends Vehicle{
    Car(){
        System.out.println("This vehicle is a car!");
    }
}
public class Inheritance {

    public static void main(String[] args) {
        Car obj = new Car();
    }
}
