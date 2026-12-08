

package com.mycompany.static_sync;


public class Static_sync {
    static synchronized void print(String msg)
    {
        System.out.print("[");
        System.out.print(msg);
        System.out.println("]");
    }
        
    public static void main(String[] args) {
        Static_sync p1 = new Static_sync();
        Static_sync p2 = new Static_sync();
        new Thread(()->p1.print("Hi")).start();
        new Thread(()->p2.print("Bye")).start();
    }
}
