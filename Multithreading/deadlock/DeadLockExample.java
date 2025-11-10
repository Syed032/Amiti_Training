package deadlock;

public class DeadLockExample {
    public static void main(String[] args) {
        Resources r1 = new Resources("Resource-1");
        Resources r2 = new Resources("Resource-2");

        Task t1 = new Task(r1, r2);
        Task t2 = new Task(r2, r1);

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t2.start();
    }

}
