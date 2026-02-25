package multithreading;

// Exercise 3: Bank Account race condition demo
class BankAccount {

    private int balance;

    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    public int getBalance() {
        return balance;
    }

   
    public void withdrawUnsafe(int amount, String who) {
        if (balance >= amount) {
            System.out.println(who + " is about to withdraw $" + amount);
            try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            balance -= amount;
            System.out.println(who + " finished withdrawal. Balance = $" + balance);
        } else {
            System.out.println(who + " tried to withdraw $" + amount +
                               " but NOT enough funds. Balance = $" + balance);
        }
    }

    
    public synchronized void withdrawSafe(int amount, String who) {
        if (balance >= amount) {
            System.out.println("[SYNC] " + who + " is about to withdraw $" + amount);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            balance -= amount;
            System.out.println("[SYNC] " + who + " finished withdrawal. Balance = $" + balance);
        } else {
            System.out.println("[SYNC] " + who + " tried to withdraw $" + amount +
                               " but NOT enough funds. Balance = $" + balance);
        }
    }
}