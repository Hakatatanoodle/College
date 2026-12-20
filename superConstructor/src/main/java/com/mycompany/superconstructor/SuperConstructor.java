
package com.mycompany.superconstructor;

class Animal{
    Animal(){
        System.out.println("Animal is created");
    }
}

class Dog extends Animal{
    Dog(){
        super();//Super constructor calling the construcotr of the base class
        System.out.println("Dog is created");
    }
}
public class SuperConstructor {

    public static void main(String[] args) {
        Dog d = new Dog();
    }
}
