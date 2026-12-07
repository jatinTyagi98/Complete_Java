package Mutithreading;

public class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Running");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public static void main(String ...args) throws InterruptedException {
        MyThread t1 = new MyThread();
        System.out.println(t1.getState()); // New
        t1.start(); // NEW -> RUNNABLE
        System.out.println(t1.getState()); // RUNNABLE
        Thread.sleep(100);
        System.out.println(t1.getState()); // TIMED_WAITING because run method is on sleep
        t1.join();
        System.out.println(t1.getState()); // Wait until t1 gets finished and then terminate the thread


    }
}
