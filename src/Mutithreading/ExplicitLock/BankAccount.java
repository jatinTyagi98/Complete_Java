package Mutithreading.ExplicitLock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {

    private int balance = 100;

    private final Lock lock = new ReentrantLock();

    public void withdraw( int amount ) {
        try {
            System.out.println(Thread.currentThread().getName() + " is trying to withdraw " + amount);
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                System.out.println(Thread.currentThread().getName() + " got the access ");
                if(amount <= balance) {
                    try {
                        Thread.sleep(3000);
                        balance -= amount;
                        System.out.println(" amount withdrawn by " + Thread.currentThread().getName() + " current balance is: " + balance);
                    } catch (Exception e) {
                        Thread.currentThread().interrupt(); // this is an important step because
                        //when thread is interrupted then it may lose it's state if we don't apply it and if we use any logger
                        // logic here we won't be able to catch the exact cause
                    } finally {
                        lock.unlock();
                    }
                }
                else {
                    System.out.println(" Insufficient Balance ");
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " could not acquire the lock, will try again ");
            }

        } catch(InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.println(e + "Exception Caught");
        }
//        if(Thread.currentThread().isInterrupted()) {
//            logger logic
//        } we can use this kind of block if we have the thread interrupted info
    }
}
