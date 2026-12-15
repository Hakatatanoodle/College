//program to implement parameterized constructor

package com.mycompany.parameterized;


public class Parameterized {
    String name;
    int age;
    Parameterized(String name,int age){
        this.name = name;
        this.age = age;
    }
    
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
    public static void main(String[] args) {
        Parameterized p = new Parameterized("Yochan Kulung",20);
        p.display();
    }
}
