
package com.mycompany.rectangle;

class Rect{
    private double length,breadth;
    public void getData(double l , double b){
        this.length = l;
        this.breadth = b;
    }
    public void displayArea(){
        System.out.println("Area: "+length*breadth);
    }
}

public class Rectangle {

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        double len , bre;
        System.out.println("Enter the length of the rectangle:");
        len = sc.nextDouble();
        System.out.println("Enter the breadth of the rectangle:");
        bre = sc.nextDouble();
        Rect r = new Rect();
        r.getData(len, bre);
        r.displayArea();
        sc.close();
    }
}
