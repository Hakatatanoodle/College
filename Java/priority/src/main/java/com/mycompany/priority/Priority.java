
package com.mycompany.priority;


public class Priority extends Thread{
    
    public void run()
    {
        System.out.println(getName()+"is running with priority: "+getPriority());
    }

    public static void main(String[] args) {
        Priority t1 = new Priority();
        Priority t2 = new Priority();
        t1.setName("High priority Thread");
        t2.setName("Low priority Thread");
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        
        t1.start();
        t2.start();
    }
}
