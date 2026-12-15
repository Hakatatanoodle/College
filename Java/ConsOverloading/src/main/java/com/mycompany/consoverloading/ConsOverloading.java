
//Constructor overloading
package com.mycompany.consoverloading;

class Car{
    String brand;
    String model;
    int year;
    
    Car(){
        this.brand="Unknown";
        this.model = "Unknown";
        this.year = 0;
    }
    
    Car(String brand,String model){
        this.brand = brand;
        this.model = model;
        this.year= 2026;
    }
    
    Car(String brand,String model,int year){
        this.brand =brand;
        this.model =model;
        this.year = year;
    }
    
    void display(){
        System.out.println(brand+" "+model+"("+year+")");
    }   
}

public class ConsOverloading {
    
    public static void main(String[] args) {
        Car c1 = new Car();
        Car c2 = new Car("Tesla ","Model 3");
        Car c3 = new Car("Ford","Mustang",1996);
        
        c1.display();
        c2.display();
        c3.display();
        
    }
}
