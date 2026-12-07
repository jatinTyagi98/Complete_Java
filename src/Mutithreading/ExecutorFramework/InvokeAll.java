package Mutithreading.ExecutorFramework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class InvokeAll {

    public static void main(String ...args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        Callable<Integer> callable1 = () -> {
            Thread.sleep(1000);
            System.out.println("Callable 1 Ran");
            return 1;
        };

        Callable<Integer> callable2 = () -> {
            Thread.sleep(1000);
            System.out.println("Callable 2 ran");
            return 2;
        };

        Callable<Integer> callable3 = () -> {
            Thread.sleep(1000);
            System.out.println("Callable 3 Ran");
            return 3;
        };
        List<Callable<Integer>> list = Arrays.asList(callable1, callable2, callable3);

        List<Future<Integer>> futures = null;
        try {
            //futures = executor.invokeAll(); // this will wait until all tasks are complete
            futures = executor.invokeAll(list, 1, TimeUnit.SECONDS); // this is with time limit, if in this given time,
            // some tasks remain unexecuted then it will only execute the completed ones and cancel the remaining tasks.
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

//        try {
//            Integer i = executor.invokeAny(list); ///It will execute the first completed task
//            //and it will not return future it will directly return the Integer
//            System.out.println(i);
//        } catch (ExecutionException | InterruptedException e) {
//            throw new RuntimeException(e);
//        }

        for(Future<Integer> f : futures) {
            try {
                System.out.println(f.get());
            } catch (CancellationException e) {

            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
        executor.shutdown();
        System.out.println("End of code");

    }
}
