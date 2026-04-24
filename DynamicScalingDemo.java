public class DynamicScalingDemo {

    static class MathTask implements Runnable {
        @Override
        public void run() {
            double sum = 0;

            for (int i = 0; i < 10_000_000; i++) {
                sum += i * i;
            }
        }
    }

    public static void runWithThreads(int threadCount) {
        Thread[] threads = new Thread[threadCount];

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(new MathTask());
            threads[i].start();
        }

        for (int i = 0; i < threadCount; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted.");
            }
        }

        long endTime = System.currentTimeMillis();

        System.out.println("Threads used: " + threadCount);
        System.out.println("Time taken: " + (endTime - startTime) + " ms");
        System.out.println();
    }

    public static void main(String[] args) {
        int coreCount = Runtime.getRuntime().availableProcessors();

        System.out.println("Available logical processors: " + coreCount);
        System.out.println();

        runWithThreads(1);
        runWithThreads(coreCount);
    }
}
