package Mutithreading.syncronisation;

public class Counter {
    private int count;

    public synchronized void increment() {
        count++;
    }

//    public void increment() {
//     synchronized (this){  -> this is called syncronised block, ye dono same hi h
//        count++;
//    };
//    }


    public int getCount() {
        return count;
    }
}
