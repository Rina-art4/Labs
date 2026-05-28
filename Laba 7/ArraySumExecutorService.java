import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ArraySumExecutorService {
    public static void main(String[] args) throws InterruptedException {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16};
        int numThreads = 4;
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);

        int partSize = array.length / numThreads;
        int[] partialSums = new int[numThreads];

        for (int i = 0; i < numThreads; i++) {
            final int start = i * partSize;
            final int end = (i == numThreads - 1) ? array.length : start + partSize;
            final int threadIndex = i;

            executor.submit(() -> {
                int sum = 0;
                for (int j = start; j < end; j++) {
                    sum += array[j];
                }
                partialSums[threadIndex] = sum;
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        int total = 0;
        for (int s : partialSums) {
            total += s;
        }

        System.out.println("Total sum: " + total);
    }
}