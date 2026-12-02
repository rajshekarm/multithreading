
import Futures.FutureTask;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {

    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(5);

        Future<String> result = executor.submit(new FutureTask());

        while (!result.isDone()) {
            System.out.println("Main Thread is waiting for task to be completed");
        }

        //this blocks the main thread
        String res = result.get();

        System.out.println(res);

        executor.shutdown();
    }
}
