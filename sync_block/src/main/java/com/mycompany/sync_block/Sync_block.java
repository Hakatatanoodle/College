

package com.mycompany.sync_block;

public class Sync_block {
    
    void print(String msg)
    {
        System.out.print("[");//not locked
        synchronized(this)//only this part is locked
        {
            System.out.print(msg);
        }
        System.out.println("]");//Not locked
    }
    
    public static void main(String[] args) {
        Sync_block p = new Sync_block();
        new Thread(()->p.print("Hi")).start();
        new Thread(()->p.print("Bye")).start();
    }
}
