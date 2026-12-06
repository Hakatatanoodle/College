
package com.mycompany.mavenproject13;

//public class Mavenproject13 extends Thread {
//    
//    public void run()
//    {
//        System.out.println("Thread is running!");
//    }
//
//    public static void main(String[] args) {
//        Mavenproject13 t1 =new Mavenproject13();
//        t1.start();
//    }
//    
//}

public class Mavenproject13 implements Runnable {
    
    public void run()
    {
        System.out.println("Thread is running!");
    }

    public static void main(String[] args) {
        Mavenproject13 m1 =new Mavenproject13();
        Thread t1 = new Thread(m1);
        t1.start();
    }
    
}
