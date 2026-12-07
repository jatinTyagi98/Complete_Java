package Mutithreading.syncronisation;

public class test {
    public static void main(String[] args) {
        Counter counter = new Counter();

        NewThread t1 = new NewThread(counter);
        NewThread t2 = new NewThread(counter);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println(counter.getCount()); // here we are going to see multiple values and sometimes 2000
        //because we are sharing the same object in the thread and whenever the count gets increased it will be read
        //by both the Threads hence there is discrepancy in the values.

        //when we use synchronized method or block in the increment function then it will run one thread at a time

    }
}
