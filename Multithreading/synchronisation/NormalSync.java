package synchronisation;

public class NormalSync {
    public static void main(String[] args) {
        bankAccount b1 = new bankAccount();

        Runnable r1 = new Runnable() {
            public void run() {
                b1.withdraw(700);
            }
        };

        Runnable r2 = new Runnable() {
            public void run() {
                b1.withdraw(500);
            }
        };

        Thread t1 = new Thread(r1, "Syed");
        Thread t2 = new Thread(r2, "abdul");

        t1.start();
        t2.start();

    }

}
