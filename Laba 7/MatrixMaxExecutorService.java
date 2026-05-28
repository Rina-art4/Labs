import java.util.concurrent.*;

public class MatrixMaxExecutorService {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int[][] matrix = {
            { 1,  5,  3, 19},
            {21,  2,  4,  1},
            { 7, 13,  9,  2},
            { 5,  8, 27,  3}
        };

        int numThreads = matrix.length;
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        Future<Integer>[] futures = new Future[numThreads];

        for (int i = 0; i < numThreads; i++) {
            final int rowIndex = i;
            futures[i] = executor.submit(() -> {
                int max = matrix[rowIndex][0];
                for (int val : matrix[rowIndex]) {
                    if (val > max) max = val;
                }
                return max;
            });
        }

        executor.shutdown();

        int globalMax = Integer.MIN_VALUE;
        for (Future<Integer> future : futures) {
            int rowMax = future.get();
            if (rowMax > globalMax) globalMax = rowMax;
        }

        System.out.println("Max element in matrix: " + globalMax);
    }
}