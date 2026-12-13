

package com.mycompany.overriding;

abstract class User{
    protected String name;
    protected String address;
    protected int age;
    public abstract void getUserValue();
    public abstract void displayUserValue();
}

class UserDetails extends User {
    @Override
    public void getUserValue(){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Enter name of user : ");
        name = sc.nextLine();
        System.out.println("Enter address of user : ");
        address = sc.nextLine();
        System.out.println("Enter age of user : ");
        age = sc.nextInt();    
    }
    
    @Override
    public void displayUserValue(){
        System.out.println("Name: "+name);
        System.out.println("Address: "+address);
        System.out.println("Age: "+age);
    }
}

public class Overriding {
    

    public static void main(String[] args) {
        User u = new UserDetails();
        u.getUserValue();
        u.displayUserValue();
    }
}
