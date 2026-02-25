package multithreading;


class GreeterTask implements Runnable {

    @Override
    public void run() {
        
        String threadName = Thread.currentThread().getName();

        for (int i = 1; i <= 5; i++) {
            System.out.println("Hello from " + threadName + " (" + i + ")");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(threadName + " was interrupted");
                Thread.currentThread().interrupt(); 
            }
        }
    }
}