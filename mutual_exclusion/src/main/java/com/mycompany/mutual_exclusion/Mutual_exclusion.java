

package com.mycompany.mutual_exclusion;

public class Mutual_exclusion {
    synchronized void print(String msg)
    {
        System.out.print("[");
        System.out.print(msg);
        System.out.print("]");
    }
    
    
    public static void main(String[] args) {
        Mutual_exclusion p = new Mutual_exclusion();
        //This line creats a new thread using a lamda expression (()->p concurrently
        new Thread(()->p.print("Hi")).start();
        new Thread(()->p.print("Bye")).start();
    }
}
