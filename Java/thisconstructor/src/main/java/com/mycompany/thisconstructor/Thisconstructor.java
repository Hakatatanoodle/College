package com.mycompany.thisconstructor;

class B{
    Thisconstructor obj;
    B(Thisconstructor obj){
        this.obj = obj;
    }
    void display(){
        System.out.println(obj.data);
    }
}


public class Thisconstructor {
    int data = 10;
    Thisconstructor(){
        B b = new B(this);//passing this as an argument in constructor 
        b.display();
    }
    public static void main(String[] args) {
        Thisconstructor a = new Thisconstructor();
    }
}
