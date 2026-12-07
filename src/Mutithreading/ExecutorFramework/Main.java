package Mutithreading.ExecutorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        for(int i=1; i<10; i++) {
            int finalI = i;
            executorService.submit(() ->{
                long result = factorial(finalI);
                System.out.println(result);
            });
        }
        executorService.shutdown(); // ye peeche k threads ko free krta rhega ya shutdown krdega
        // lekin iske baad koi or task hum submit nhi kra skte.
        // Or agar iske baad koi or code likha h to vo phle chal jayega iske khatam hone ka wait nhi krega
        //agar wait krana h to hume ek method or likhna pdega
        try {
            executorService.awaitTermination(100, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Total time taken by thread : " + (System.currentTimeMillis() - startTime));

    }

    public static long factorial(long number) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        long fact = 1;
        for(int i=1; i<=number; i++) {
            fact = fact * i;
        }
        return fact;
    }
}

