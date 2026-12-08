

package com.mycompany.thread_comm;


class Customer
{
    //creating a withdraw() method which calls the wati() method
    int amount = 10000;
    synchronized void withdraw(int amount)
    {
        System.out.println("going to withdraw..");
        if(this.amount <amount)
        {
            System.out.println("Less balance; waiting for deposit....");
            try{wait();}
            catch(Exception e){}
        }
        this.amount = amount;
        System.out.println("Withdraw completed...");
    }
    //creating a deposit() method with calls the notify() method
    synchronized void deposit(int amount)
    {
        System.out.println("going to deposit..");
        this.amount+=amount;
        System.out.println("depost completed");
        notify();
    }
}

//Creating a main class to start threads and call deposit() and withdraw()
public class Thread_comm {
    public static void main(String[] args) {
        final Customer c = new Customer();
        new Thread(){
            public void run(){c.withdraw(15000);}
        }.start();
        
        new Thread(){
            public void run(){c.deposit(15000);}
        }.start();
        }
    }
