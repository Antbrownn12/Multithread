package multithreading;


public class App {

    public static void main(String[] args) throws InterruptedException {

        
        // Exercise 1: Greeting threads
       
        System.out.println("=== Exercise 1: Greeting Threads ===");

        GreeterTask greeter = new GreeterTask();

        Thread lehman1 = new Thread(greeter, "Lehman-Thread-1");
        Thread lehman2 = new Thread(greeter, "Lehman-Thread-2");

        lehman1.start();
        lehman2.start();

       
        lehman1.join();
        lehman2.join();

        System.out.println();

        
        // Exercise 2: Thread states
        
        System.out.println("=== Exercise 2: Thread States ===");

        Runnable sleepyTask = () -> {
            try {
                Thread.sleep(2000); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Thread sleepyThread = new Thread(sleepyTask, "Sleepy-Thread");

        // a) After creation
        System.out.println("State after creation: " + sleepyThread.getState());

        // b) After start()
        sleepyThread.start();
        System.out.println("State right after start(): " + sleepyThread.getState());

        // c) While it is sleeping
        Thread.sleep(500); // wait a bit so child is definitely in sleep()
        System.out.println("State while child should be sleeping: " + sleepyThread.getState());

        // wait for child to finish
        sleepyThread.join();

        // d) After it has finished
        System.out.println("State after finished: " + sleepyThread.getState());

        System.out.println();

        
        // Exercise 3: Bank Account race condition
        
        System.out.println("=== Exercise 3: Bank Account Race Condition ===");

        
        BankAccount unsafeAccount = new BankAccount(1000);

        Runnable husbandUnsafe = () -> unsafeAccount.withdrawUnsafe(700, "Husband");
        Runnable wifeUnsafe    = () -> unsafeAccount.withdrawUnsafe(700, "Wife");

        Thread husbandThread1 = new Thread(husbandUnsafe, "Husband-Unsafe");
        Thread wifeThread1    = new Thread(wifeUnsafe, "Wife-Unsafe");

        husbandThread1.start();
        wifeThread1.start();

        husbandThread1.join();
        wifeThread1.join();

        System.out.println("Final balance (UNSAFE): $" + unsafeAccount.getBalance());
        System.out.println();

      
        BankAccount safeAccount = new BankAccount(1000);

        Runnable husbandSafe = () -> safeAccount.withdrawSafe(700, "Husband");
        Runnable wifeSafe    = () -> safeAccount.withdrawSafe(700, "Wife");

        Thread husbandThread2 = new Thread(husbandSafe, "Husband-Safe");
        Thread wifeThread2    = new Thread(wifeSafe, "Wife-Safe");

        husbandThread2.start();
        wifeThread2.start();

        husbandThread2.join();
        wifeThread2.join();

        System.out.println("Final balance (SAFE, synchronized): $" + safeAccount.getBalance());

        System.out.println();


        // Exercise 4: join() and heavy calculation

        System.out.println("=== Exercise 4: join() with Heavy Calculation ===");

        HeavyCalculationTask calcTask = new HeavyCalculationTask();
        Thread calcThread = new Thread(calcTask, "Calc-Thread");

        calcThread.start();

        System.out.println("Main thread is waiting for the heavy calculation to finish...");

        
        calcThread.join();

        System.out.println("Calculation Finished: " + calcTask.getResult());

        System.out.println("=== All exercises finished ===");
    }
}