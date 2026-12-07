package Mutithreading.ExplicitLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReantrantLockExample {

    private final Lock lock = new ReentrantLock();

    public void outerMethod() {
        lock.lock(); //count : 1
        try {
            System.out.println("Outer method called");
            innerMethod(); //gives count:1
        } finally {
            lock.unlock(); //count : 1-1 = 0
        }
    }

    public void innerMethod() {
        lock.lock(); //count : 2
        try {
            System.out.println("Inner method called");
        } finally {
            lock.unlock(); //count : 2-1 = 1
        }
    }

    public static void main(String[] args) {
        ReantrantLockExample ex = new ReantrantLockExample();
        ex.outerMethod();
    }
}

// This is a deadlock situation where outerMethod acquires the lock and called innerMethod and then
// Inner method tries to acquire the lock as well, but it waits for the outer method's lock to get unlock
// so they are dependent on each other, this is called deadlock

//But we are using Reentrant Lock here, which keeps a count of lock(increase the count) and unlock(decrease the count),
// and in this case
// outerMethod called -> lock count : 0 -> 1
// then, innerMethod called -> lock count : 1 -> 2
// then, innerMethod's unlock called -> lock count : 2 -> 1
// then outerMethod's unlock called -> lock count : 1 -> 0
// hence it will execute it and give output
//Outer method called
//Inner method called
