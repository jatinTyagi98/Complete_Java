package Mutithreading.ExplicitLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FairLockExample {

    private final Lock fairLock = new ReentrantLock(true);

    public void accessResource() {
        fairLock.lock();
        try {
            System.out.println("lock accessed by " + Thread.currentThread().getName());
            Thread.sleep(1000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("Lock released by " + Thread.currentThread().getName());
            fairLock.unlock();
        }

    }

    public static void main(String[] args) {
        FairLockExample lock = new FairLockExample();

        Runnable task = new Runnable() {
            @Override
            public void run() {
                lock.accessResource();
            }
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");
        Thread t3 = new Thread(task, "Thread 3");

        t1.start();
        t2.start();
        t3.start();
    }
}

//lock accessed by Thread 1
//Lock released by Thread 1
//lock accessed by Thread 2
//Lock released by Thread 2
//lock accessed by Thread 3
//Lock released by Thread 3

// It will be printed in a synchronized order as it is a fair Lock,
// so every thread will acquire and release the lock only then it will go to another thread