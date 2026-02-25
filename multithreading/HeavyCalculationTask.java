package multithreading;

// Exercise 4: Heavy calculation with join()
class HeavyCalculationTask implements Runnable {

    private long result = 0;

    public long getResult() {
        return result;
    }

    @Override
    public void run() {
        long sum = 0;

        
        for (long i = 1; i <= 1_000_000_000L; i++) {
            sum += i;
        }

        result = sum;
    }
}