package Mutithreading;

public class PriorityThread  extends  Thread{
    public PriorityThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for(int i = 0; i<=5; i++) {
            String s = " ";
            for(int j=0; j<1000; j++) {
                s += "a-";
            }
            Thread.yield(); // it hints the thread to free the scheduler for other threads as well
            System.out.println(Thread.currentThread().getName() + " Priority " + Thread.currentThread().getPriority() + " count: " + i);
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("thread is interrupted " + e);
        }
    }

    public static void main(String[] args) {
        PriorityThread l = new PriorityThread("low");
        PriorityThread m = new PriorityThread("medium");
//        PriorityThread h = new PriorityThread("high");

//        l.setPriority(Thread.MIN_PRIORITY);
//        m.setPriority(Thread.NORM_PRIORITY);
//        h.setPriority(Thread.MAX_PRIORITY);

        l.start();
        m.start();
//        l.setDaemon(); ->  this will tell the schedular that I will not wait for this thread
//            and once all the threads are done I will stop executing this thread as well
//        h.start();
//        l.interrupt();

    }

}
